package com.ra.session8.repository;

import com.ra.session8.model.Category;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;
/*Bắt buộc phải có transaction trong trường hợp xử lí update và create*/
@Transactional
@Repository
public class CategoryRepositoryImp implements CategoryRepository{

    //tiêm entityManager
    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public List<Category> findAll(int page, int size, String searchName) {
        String hql="from Category c where c.catalogName like :searchName";
        /* Category.class kết quả trả về sẽ là đối tượng Category
        * setFirstResult : bỏ qua bao nhiêu bản ghi
        * setMaxResults: lấy tối đa bao nhiêu bản ghi, tức chính bằng số lượng bảng ghi trên một trang*/
        List<Category> listCategory=entityManager.createQuery(hql,Category.class)
                .setParameter("searchName",'%'+searchName+'%')
                .setFirstResult((page-1)*size)
                .setMaxResults(size).getResultList();
        return listCategory;
    }

    @Override
    public long countTotalElement(String searchName) {
        String hql="from Category c where c.catalogName like :searchName";
        List<Category> categoryList=entityManager.createQuery(hql,Category.class)
                .setParameter("searchName",'%'+searchName+'%').getResultList();
        return categoryList.size();
    }

    @Override
    public boolean create(Category category) {
        try {
         entityManager.persist(category);
         return true;
        }catch (Exception e){
            e.printStackTrace();
        }return false;
    }

    @Override
    public boolean update(Category category) {
        try {
          entityManager.merge(category);
          return true;
        }catch (Exception e){
           e.printStackTrace();
        } return false;
    }


    @Override
    public Category findById(long id) {
       return entityManager.find(Category.class,id);

    }
    /*Thay vì truyền trực tiếp đối tượng vào để xóa thì ta truyền id,
    sau đó dùng entityManager để truy xuất đối tượng bằng id, rồi dùng entityManager để xóa,
    khi truyền trực tiếp thì đối tượng đó không được quản lí bởi entityManager nên không xóa được*/
    @Override
    public boolean delete(long id) {
       try {
           Category category=entityManager.find(Category.class,id);
           entityManager.remove(category);
           return true;

       }catch (Exception e){
           e.printStackTrace();
       }return false;
    }


}
