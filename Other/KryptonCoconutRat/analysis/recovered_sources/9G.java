/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public abstract class 9G {
    public abstract 1I 8() throws 6w;

    protected 1I 3(ClassLoader classLoader, String string) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
        1I i = null;
        Class<?> clazz = null;
        clazz = classLoader == null ? Class.forName(string) : classLoader.loadClass(string);
        Object obj = clazz.newInstance();
        i = (1I)obj;
        return i;
    }
}

