package cn.zeke.middleware.ormFramework.test.dao;

import cn.zeke.middleware.ormFramework.test.po.User;

public interface IUserDao {

     User queryUserInfoById(Long id);

}
