package com.ra.session8.repository;

import com.ra.session8.model.Book;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;
@Repository
public class BookRepositoryImp implements BookRepository{
    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public List<Book> getAllPagination(int page, int size,String searchTitle) {
        List<Book> books=entityManager.createQuery("from Book b where b.bookTitle like :searchTitle",Book.class)
                .setParameter("searchTitle",'%'+searchTitle+'%')
                .setFirstResult((page-1)*size)
                .setMaxResults(size).getResultList();
        return books;
    }

    @Override
    public long countElement(String searchTitle) {
        List<Book> books=entityManager.createQuery("from Book b where b.bookTitle like :searchTitle",Book.class)
                .setParameter("searchTitle",'%'+searchTitle+'%')
                .getResultList();
        return books.size();
    }
@Transactional
    @Override
    public boolean deleteBook(long id) {
        Book book=entityManager.find(Book.class,id);
        try {
            entityManager.remove(book);
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;}

    }
@Transactional
    @Override
    public boolean updateBook(Book book) {
        try {
            entityManager.merge(book);
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;}

    }

    @Override
    public Book findById(long id) {
        return entityManager.find(Book.class,id);
    }
}
