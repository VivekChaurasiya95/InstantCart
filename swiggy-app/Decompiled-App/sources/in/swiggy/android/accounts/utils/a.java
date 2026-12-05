package in.swiggy.android.accounts.utils;

import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.oldapi.models.order.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29703a;
    public final /* synthetic */ Ref$ObjectRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f29705d;

    public /* synthetic */ a(Ref$ObjectRef ref$ObjectRef, String str, String str2, int i2) {
        this.f29703a = i2;
        this.b = ref$ObjectRef;
        this.f29704c = str;
        this.f29705d = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String name;
        h hVarA;
        String strB;
        h hVarA2;
        String strB2;
        h hVarA3;
        Boolean boolA;
        String name2;
        h hVarA4;
        String strB3;
        h hVarA5;
        String strB4;
        h hVarA6;
        Boolean boolA2;
        int i2 = this.f29703a;
        String str = "";
        boolean zT = true;
        String str2 = this.f29705d;
        String str3 = this.f29704c;
        Ref$ObjectRef ref$ObjectRef = this.b;
        String str4 = (String) obj;
        switch (i2) {
            case 0:
                str4.getClass();
                try {
                    r rVar = t.f32023a;
                    rVar.getClass();
                    in.swiggy.android.tejas.oldapi.models.order.c cVar = (in.swiggy.android.tejas.oldapi.models.order.c) rVar.b(str4, in.swiggy.android.tejas.oldapi.models.order.c.INSTANCE.serializer());
                    in.swiggy.android.tejas.oldapi.models.order.b bVarB = cVar.getCategoryAttributes();
                    boolean zBooleanValue = (bVarB == null || (hVarA3 = bVarB.getIssueTypeInfo()) == null || (boolA = hVarA3.getEnabled()) == null) ? false : boolA.booleanValue();
                    in.swiggy.android.tejas.oldapi.models.order.b bVarB2 = cVar.getCategoryAttributes();
                    if (bVarB2 != null && (hVarA2 = bVarB2.getIssueTypeInfo()) != null && (strB2 = hVarA2.getIssueType()) != null) {
                        zT = StringsKt.T(strB2);
                    }
                    if (zBooleanValue && !zT) {
                        in.swiggy.android.tejas.oldapi.models.order.b bVarB3 = cVar.getCategoryAttributes();
                        if (bVarB3 != null && (hVarA = bVarB3.getIssueTypeInfo()) != null && (strB = hVarA.getIssueType()) != null) {
                            str = strB;
                        }
                        ref$ObjectRef.f87429a = x.t(str3, "{order_param}", str, false);
                    }
                } catch (Exception e2) {
                    ref$ObjectRef.f87429a = str2;
                    if (b.class.isAnonymousClass()) {
                        name = b.class.getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    } else {
                        name = b.class.getSimpleName();
                        if (name.length() > 23) {
                            name = name.substring(0, 23);
                        }
                    }
                    w.l(name, e2);
                }
                break;
            default:
                str4.getClass();
                try {
                    r rVar2 = t.f32023a;
                    rVar2.getClass();
                    in.swiggy.android.tejas.oldapi.models.order.c cVar2 = (in.swiggy.android.tejas.oldapi.models.order.c) rVar2.b(str4, in.swiggy.android.tejas.oldapi.models.order.c.INSTANCE.serializer());
                    in.swiggy.android.tejas.oldapi.models.order.b bVarB4 = cVar2.getCategoryAttributes();
                    boolean zBooleanValue2 = (bVarB4 == null || (hVarA6 = bVarB4.getIssueTypeInfo()) == null || (boolA2 = hVarA6.getEnabled()) == null) ? false : boolA2.booleanValue();
                    in.swiggy.android.tejas.oldapi.models.order.b bVarB5 = cVar2.getCategoryAttributes();
                    if (bVarB5 != null && (hVarA5 = bVarB5.getIssueTypeInfo()) != null && (strB4 = hVarA5.getIssueType()) != null) {
                        zT = StringsKt.T(strB4);
                    }
                    if (zBooleanValue2 && !zT) {
                        in.swiggy.android.tejas.oldapi.models.order.b bVarB6 = cVar2.getCategoryAttributes();
                        if (bVarB6 != null && (hVarA4 = bVarB6.getIssueTypeInfo()) != null && (strB3 = hVarA4.getIssueType()) != null) {
                            str = strB3;
                        }
                        ref$ObjectRef.f87429a = x.t(str3, "{order_param}", str, false);
                    }
                } catch (Exception e3) {
                    ref$ObjectRef.f87429a = str2;
                    if (in.swiggy.android.orderdetails.utils.b.class.isAnonymousClass()) {
                        name2 = in.swiggy.android.orderdetails.utils.b.class.getName();
                        if (name2.length() > 23) {
                            name2 = name2.substring(name2.length() - 23, name2.length());
                        }
                    } else {
                        name2 = in.swiggy.android.orderdetails.utils.b.class.getSimpleName();
                        if (name2.length() > 23) {
                            name2 = name2.substring(0, 23);
                        }
                    }
                    w.l(name2, e3);
                }
                break;
        }
        return Unit.f87273a;
    }
}
