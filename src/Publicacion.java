public class Publicacion {
    private String ID;
    private String Autor;
    private String FechaCreacion;
    private int Likes;
    protected boolean estaActiva;

    Publicacion(String id, String autor){
        this.ID = id;
        validarAutor(autor);
        this.Likes = 0;
        this.estaActiva = true;
    }

    public void validarAutor(String autor){
        if(autor == null || autor.isEmpty()){
            System.err.println("El nombre del autor no puede estar vacio");
        }
        else if(autor.length() > 20){
            System.err.println("El nombre del autor no puede exceder los 20 caracteres");
        }
        else{
            this.Autor = autor;
        }
    }

    public String getAutor(){
        return this.Autor;
    }

    public void darLikes(){
        //this.likes = this.likes +1;
        this.Likes += 1;
    }

    public int visualizarlikes (){
        return this.Likes;
    }
}