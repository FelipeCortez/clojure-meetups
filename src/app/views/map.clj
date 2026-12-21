(ns app.views.map
  (:require [app.countries :as countries]
            [app.views.helpers :as helpers]
            [clojure.data.json :as json]
            [hiccup2.core :as h]))

(defn- marker [{:keys [slug country lat lng] :as meetup}]
  {:slug    slug
   :country country
   :format  (name (:format meetup))
   :lat     lat
   :lng     lng})

(defn- summary
  "What a pin shows on hover and click, which js/meetups.js clones from here.
  The link only makes sense where it can be clicked."
  [{:keys [name frequency] :as meetup} link?]
  [:template {:data-slug (:slug meetup)}
   [:div.meetup-tip__body
    (helpers/format-badge (:format meetup))
    [:strong.meetup-tip__name name]
    [:span.meetup-tip__place (helpers/place meetup)]
    [:span.meetup-tip__frequency frequency]
    (when link?
      [:a.meetup-tip__link {:href (helpers/meetup-path meetup)} "View meetup →"])]])

(defn- legend []
  [:ul.map-legend {:aria-label "Meetup formats"}
   (for [[k label] helpers/format-labels]
     [:li [:span {:class (str "map-legend__dot map-legend__dot--" (name k))}] label])])

(defn meetup-map
  "The Leaflet map container, a template of what each pin shows, and the JSON
  that js/meetups.js builds pins from, with the country names its filter tells
  apart from typos. The JSON escapes slashes, so no value can close the script
  tag."
  [meetups & {:keys [single?]}]
  (list
   [:div.map-wrap
    [:div#map.map {:class      (if single? "map--small" "map--large")
                   :data-mode  (when single? "single")
                   :role       "region"
                   :aria-label (if single? "Meetup location" "Map of Clojure meetups")}]
    (when-not single? (legend))]
   (for [meetup (filter :lat meetups)]
     (summary meetup (not single?)))
   [:script#meetup-data {:type "application/json"}
    (h/raw (json/write-str {:meetups   (map marker (filter :lat meetups))
                            :countries countries/names
                            :aliases   countries/aliases}))]))
