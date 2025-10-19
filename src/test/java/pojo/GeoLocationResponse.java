package pojo;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GeoLocationResponse {

    private String lat;

    @JsonProperty("long")
    private String _long;

    public String getLat() {
        return lat;
    }

    public void setLat(String lat) {
        this.lat = lat;
    }

    public String get_long() {
        return _long;
    }

    public void set_long(String _long) {
        this._long = _long;
    }
}
