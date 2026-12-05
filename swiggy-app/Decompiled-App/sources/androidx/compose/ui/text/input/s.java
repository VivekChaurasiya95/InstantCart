package androidx.compose.ui.text.input;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8526a;
    public androidx.collection.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8528d;

    public final int a() {
        androidx.collection.i iVar = this.b;
        String str = this.f8526a;
        if (iVar == null) {
            return str.length();
        }
        return iVar.h() + (str.length() - (this.f8528d - this.f8527c));
    }

    public final void b(int i2, int i3, String str) {
        if (i2 > i3) {
            androidx.compose.ui.text.internal.a.a("start index must be less than or equal to end index: " + i2 + " > " + i3);
        }
        if (i2 < 0) {
            androidx.compose.ui.text.internal.a.a("start must be non-negative, but was " + i2);
        }
        androidx.collection.i iVar = this.b;
        if (iVar != null) {
            int i4 = this.f8527c;
            int i5 = i2 - i4;
            int i6 = i3 - i4;
            if (i5 >= 0 && i6 <= iVar.h()) {
                iVar.i(i5, i6, str);
                return;
            }
            this.f8526a = toString();
            this.b = null;
            this.f8527c = -1;
            this.f8528d = -1;
            b(i2, i3, str);
            return;
        }
        int iMax = Math.max(255, str.length() + 128);
        char[] cArr = new char[iMax];
        int iMin = Math.min(i2, 64);
        int iMin2 = Math.min(this.f8526a.length() - i3, 64);
        int i7 = i2 - iMin;
        _COROUTINE.a.K(this.f8526a, cArr, 0, i7, i2);
        int i8 = iMax - iMin2;
        int i9 = iMin2 + i3;
        _COROUTINE.a.K(this.f8526a, cArr, i8, i3, i9);
        in.swiggy.android.notificationkit.processors.b.f(str, cArr, iMin);
        this.b = new androidx.collection.i(cArr, str.length() + iMin, i8);
        this.f8527c = i7;
        this.f8528d = i9;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final String toString() {
        androidx.collection.i iVar = this.b;
        String str = this.f8526a;
        if (iVar == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str, 0, this.f8527c);
        iVar.c(sb);
        String str2 = this.f8526a;
        sb.append((CharSequence) str2, this.f8528d, str2.length());
        return sb.toString();
    }
}
