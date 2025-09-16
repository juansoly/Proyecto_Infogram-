package model;

public class Image {
    private String urlImagen;
    private String username;
    private String cantidadDias;
    private String cantidadMegusta;

    public Image(String urlImagen, String username, String cantidadDias, String cantidadMegusta) {
        this.urlImagen = urlImagen;
        this.username = username;
        this.cantidadDias = cantidadDias;
        this.cantidadMegusta = cantidadMegusta;
    }

    public String getUrlImagen() {
        return urlImagen;
    }

    public void setUrlImagen(String urlImagen) {
        this.urlImagen = urlImagen;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getCantidadDias() {
        return cantidadDias;
    }

    public void setCantidadDias(String cantidadDias) {
        this.cantidadDias = cantidadDias;
    }

    public String getCantidadMegusta() {
        return cantidadMegusta;
    }

    public void setCantidadMegusta(String cantidadMegusta) {
        this.cantidadMegusta = cantidadMegusta;
    }
}
