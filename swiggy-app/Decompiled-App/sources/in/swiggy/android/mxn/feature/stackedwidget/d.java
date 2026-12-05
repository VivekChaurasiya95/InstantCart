package in.swiggy.android.mxn.feature.stackedwidget;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59153a;
    public final /* synthetic */ g b;

    public /* synthetic */ d(g gVar, int i2) {
        this.f59153a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        ArrayList arrayList;
        int i2 = this.f59153a;
        g gVar = this.b;
        String str = (String) obj;
        String str2 = (String) obj2;
        HashMap map = (HashMap) obj3;
        ArrayList arrayList2 = (ArrayList) obj4;
        switch (i2) {
            case 0:
                str.getClass();
                Function0 function0 = gVar.v;
                arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
                if (arrayList != null) {
                    if (arrayList2 != null) {
                        arrayList.addAll(arrayList2);
                    }
                    arrayList2 = arrayList;
                }
                gVar.f59164l.h(str, str2, arrayList2, map);
                break;
            case 1:
                str.getClass();
                gVar.a4(str, str2, arrayList2, map);
                break;
            case 2:
                str.getClass();
                Function0 function1 = gVar.v;
                arrayList = function1 != null ? (ArrayList) function1.invoke() : null;
                if (arrayList != null) {
                    if (arrayList2 != null) {
                        arrayList.addAll(arrayList2);
                    }
                    arrayList2 = arrayList;
                }
                gVar.f59164l.h(str, str2, arrayList2, map);
                break;
            default:
                str.getClass();
                gVar.a4(str, str2, arrayList2, map);
                break;
        }
        return Unit.f87273a;
    }
}
