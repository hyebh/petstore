package com.petstore.util;

/**
 * 品种名工具：数据库里只存了大类（猫/狗/鸟/鱼），
 * 首页楼层和详情页要显示更细的品种，这里按“大类 + 该类中第几件”给一个品种名。
 * 只是展示用的粗略划分，不追求品种准确。
 */
public class BreedUtil {

    private static final String[][] BREEDS = {
            {"英国短毛猫", "布偶猫", "暹罗猫", "橘猫", "美国短毛猫",
                    "苏格兰折耳猫", "波斯猫", "狸花猫", "银渐层", "加菲猫"},
            {"金毛寻回犬", "柯基犬", "哈士奇", "泰迪犬", "萨摩耶",
                    "边境牧羊犬", "比熊犬", "阿拉斯加雪橇犬", "拉布拉多", "博美犬"},
            {"虎皮鹦鹉", "玄凤鹦鹉", "八哥", "文鸟", "画眉鸟",
                    "牡丹鹦鹉", "鹩哥", "相思鸟", "黄鹂", "百灵鸟"},
            {"金鱼", "锦鲤", "孔雀鱼", "斗鱼", "神仙鱼",
                    "鹦鹉鱼", "地图鱼", "灯鱼", "七彩神仙", "小丑鱼"}
    };

    private BreedUtil() {
    }

    /**
     * @param categoryId 大类编号，1 猫、2 狗、3 鸟、4 鱼
     * @param no         该大类中第几件商品，从 1 开始
     * @return 对应的品种名
     */
    public static String nameOf(int categoryId, int no) {
        if (categoryId < 1 || categoryId > BREEDS.length) {
            return "宠物";
        }
        String[] arr = BREEDS[categoryId - 1];
        return arr[(no - 1 + arr.length) % arr.length];
    }
}
