package com.lab;

import com.lab.entity.Club;
import com.lab.entity.User;
import com.lab.service.ClubService;
import org.junit.Test;

import java.util.Map;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * ClubService 单元测试（组员2 模块示例）
 * 验证分页条件查询和一对多关联查询
 */
public class ClubServiceTest {

    private final ClubService service = new ClubService();

    /** 测试条件分页查询：无条件查第一页 */
    @Test
    public void testPage() {
        Map<String, Object> result = service.page("", 1, 10);
        int total = (int) result.get("total");
        System.out.println("社团总数：" + total);
        System.out.println("当前页数据：" + result.get("list"));
        assertTrue(total >= 3);
    }

    /** 测试一对多查询：查询篮球社（id=1）带出全部成员 */
    @Test
    public void testMembers() {
        Club club = service.members(1);
        System.out.println("社团：" + club.getName());
        System.out.println("成员列表：");
        for (User member : club.getMembers()) {
            System.out.println("  - " + member.getUsername() + " " + member.getRealName());
        }
        assertNotNull(club.getMembers());
    }
}
