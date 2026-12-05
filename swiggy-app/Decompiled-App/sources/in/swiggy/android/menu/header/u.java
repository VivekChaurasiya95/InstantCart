package in.swiggy.android.menu.header;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class u implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56007a;
    public final /* synthetic */ v b;

    public /* synthetic */ u(v vVar, int i2) {
        this.f56007a = i2;
        this.b = vVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        int i2 = this.f56007a;
        v vVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.grouporder.analytics.a aVar = vVar.f56010f;
                String str2 = vVar.f56008d.s;
                str = str2 != null ? str2 : "";
                in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f84381a;
                aVar2.d(aVar2.i("menu", "click-grp-invite-button", "invite-grp-cart", "-", in.swiggy.grouporder.analytics.a.b(aVar, str), aVar.c()));
                vVar.f56011g.f56022a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.menucommons.datamodel.l.f56075a));
                return Unit.f87273a;
            case 1:
                String str3 = vVar.f56009e.f84377f;
                if (str3 == null) {
                    return null;
                }
                in.swiggy.grouporder.analytics.a aVar3 = vVar.f56010f;
                String str4 = vVar.f56008d.s;
                str = str4 != null ? str4 : "";
                in.swiggy.android.analytics.interfaces.a aVar4 = aVar3.f84381a;
                aVar4.d(aVar4.i("menu", "click-grp-leave-button", "leave-grp-cart", "-", in.swiggy.grouporder.analytics.a.b(aVar3, str), aVar3.c()));
                in.swiggy.android.menu.impl.a aVar5 = vVar.f56011g;
                u uVar = new u(vVar, 4);
                aVar5.getClass();
                aVar5.f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.c0(str3, uVar)));
                return Unit.f87273a;
            case 2:
                in.swiggy.grouporder.m mVar = vVar.f56008d;
                String str5 = mVar.t;
                if (str5 == null) {
                    return null;
                }
                in.swiggy.grouporder.analytics.a aVar6 = vVar.f56010f;
                String str6 = mVar.s;
                str = str6 != null ? str6 : "";
                in.swiggy.android.analytics.interfaces.a aVar7 = aVar6.f84381a;
                aVar7.d(aVar7.i("menu", "click-grp-delete-button", "delete-grp-cart", "-", in.swiggy.grouporder.analytics.a.b(aVar6, str), aVar6.c()));
                in.swiggy.android.menu.impl.a aVar8 = vVar.f56011g;
                u uVar2 = new u(vVar, 3);
                aVar8.getClass();
                aVar8.f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.e(str5, uVar2)));
                return Unit.f87273a;
            case 3:
                vVar.f56011g.g();
                return Unit.f87273a;
            default:
                vVar.f56011g.g();
                return Unit.f87273a;
        }
    }
}
