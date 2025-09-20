package br.com.api.produtos.servico;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import br.com.api.produtos.modelo.ProdutoModelo;
import br.com.api.produtos.modelo.RespostaModelo;
import br.com.api.produtos.repositorio.ProdutoRepositorio;


@Service
public class ProdutoServico {

    private final ProdutoRepositorio pr;

    public ProdutoServico(ProdutoRepositorio pr) {
        this.pr = pr;
    }

    // ou, se preferir o @Autowired:
    // @Autowired
    // private ProdutoRepositorio pr;
    
    //metodo para listar produto
    public Iterable<ProdutoModelo> listar() {
        return pr.findAll();
    }
     
    

    //metodo para cadastrar ou alterar produto 
    public ResponseEntity<?> cadastrarAlterar(ProdutoModelo pm, String acao) {
       
        RespostaModelo rm = new RespostaModelo();
        if (pm.getNome() == null || pm.getNome().trim().isEmpty()) {
            rm.setMensagem("O nome do produto é obrigatório!");
            return new ResponseEntity<>(rm, HttpStatus.BAD_REQUEST);
        } else if (pm.getMarca() == null || pm.getMarca().trim().isEmpty()) {
            rm.setMensagem("O nome da marca é obrigatório!");
            return new ResponseEntity<>(rm, HttpStatus.BAD_REQUEST);
        } else {
           if (acao.equals("cadastrar")){
             return new ResponseEntity<>(pr.save(pm), HttpStatus.CREATED);
           }else{
             return new ResponseEntity<>(pr.save(pm), HttpStatus.OK);
           }
        }
    }

    // método para remover produto
    public ResponseEntity<RespostaModelo> remover(long codigo){
         pr.deleteById(codigo);
         RespostaModelo rm = new RespostaModelo();
         rm.setMensagem("O produto foi removido com sucesso");
         return ResponseEntity.ok(rm);
    }
}
