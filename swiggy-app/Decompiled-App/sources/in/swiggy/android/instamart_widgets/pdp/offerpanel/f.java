package in.swiggy.android.instamart_widgets.pdp.offerpanel;

import in.swiggy.android.instamart_base.product.OfferPanel;
import in.swiggy.android.instamart_base.product.transformers.ImItemTransformer;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f54807a;
    public final in.swiggy.android.commonsui.utils.dls.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f54808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f54809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.b f54810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.b f54811f;

    public f(in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.mvvm.services.k kVar, dagger.b bVar, dagger.b bVar2) {
        jVar.getClass();
        iVar.getClass();
        aVar.getClass();
        kVar.getClass();
        bVar.getClass();
        bVar2.getClass();
        this.f54807a = jVar;
        this.b = iVar;
        this.f54808c = aVar;
        this.f54809d = kVar;
        this.f54810e = bVar;
        this.f54811f = bVar2;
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
    public final ArrayList a(String str, List list, String str2, boolean z) {
        in.swiggy.android.mvvm.base.a eVar;
        str.getClass();
        list.getClass();
        str2.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (!Intrinsics.e(((OfferPanel) obj).getOfferType(), ImItemTransformer.CBCC_CASHBACK)) {
                arrayList.add(obj);
            }
        }
        boolean z2 = arrayList.size() == 1;
        ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
        int i2 = 0;
        for (Object obj2 : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            OfferPanel offerPanel = (OfferPanel) obj2;
            in.swiggy.android.commonsui.utils.dls.j jVar = this.f54807a;
            in.swiggy.android.commonsui.utils.dls.i iVar = this.b;
            if (z) {
                offerPanel.getClass();
                in.swiggy.android.analytics.interfaces.a aVar = this.f54808c;
                aVar.getClass();
                jVar.getClass();
                iVar.getClass();
                in.swiggy.android.mvvm.services.k kVar = this.f54809d;
                kVar.getClass();
                eVar = new g(i2, str2, str, offerPanel, aVar, jVar, iVar, kVar, z2, true);
                this.f54811f.injectMembers(eVar);
                eVar.init();
            } else {
                eVar = new e(i2, str2, str, offerPanel, this.f54808c, jVar, iVar, this.f54809d, z2, false);
                this.f54810e.injectMembers(eVar);
                eVar.init();
            }
            arrayList2.add(eVar);
            i2 = i3;
        }
        return arrayList2;
    }
}
