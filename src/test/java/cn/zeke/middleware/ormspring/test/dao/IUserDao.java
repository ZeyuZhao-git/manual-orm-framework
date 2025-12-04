package cn.zeke.middleware.ormspring.test.dao;


import cn.zeke.middleware.ormspring.test.po.User;

public interface IUserDao {

     User queryUserInfoById(Long id);

}
