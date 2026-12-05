package in.swiggy.android.feature.landing;

import android.view.View;
import android.view.ViewStub;
import androidx.compose.runtime.w2;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.databinding.i0;
import in.swiggy.android.feature.landing.viewmodel.u;
import in.swiggy.android.feature.menuv2.viewmodel.h;
import in.swiggy.android.partialcart.p;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49263a;
    public final /* synthetic */ LandingCollectionFragment b;

    public /* synthetic */ e(LandingCollectionFragment landingCollectionFragment, int i2) {
        this.f49263a = i2;
        this.b = landingCollectionFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ViewStub viewStub;
        ViewStub viewStub2;
        int i2 = this.f49263a;
        char c2 = 1;
        Object objInflate = null;
        LandingCollectionFragment landingCollectionFragment = this.b;
        switch (i2) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i3 = LandingCollectionFragment.X1;
                in.swiggy.android.fragmentservices.impl.e eVar = landingCollectionFragment.p0;
                if (eVar != null) {
                    eVar.a(zBooleanValue);
                    return Unit.f87273a;
                }
                Intrinsics.l("locationComponentService");
                throw null;
            case 1:
                int i4 = LandingCollectionFragment.X1;
                ((in.swiggy.android.listingkit.handlers.c) landingCollectionFragment.u1()).x0((String) obj, RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE);
                return Unit.f87273a;
            case 2:
                int i5 = LandingCollectionFragment.X1;
                ((i0) landingCollectionFragment.t1()).L.requestFocus();
                ((i0) landingCollectionFragment.t1()).L.sendAccessibilityEvent(8);
                return Unit.f87273a;
            case 3:
                Boolean bool = (Boolean) obj;
                int i6 = LandingCollectionFragment.X1;
                u uVar = (u) landingCollectionFragment.u1();
                bool.getClass();
                uVar.J4(bool.booleanValue());
                return Unit.f87273a;
            case 4:
                int i7 = LandingCollectionFragment.X1;
                if (!((u) landingCollectionFragment.u1()).g1) {
                    ((u) landingCollectionFragment.u1()).O4().f();
                }
                return Unit.f87273a;
            case 5:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                int i8 = LandingCollectionFragment.X1;
                androidx.compose.runtime.internal.b bVar = ((i0) landingCollectionFragment.t1()).I.w;
                bVar.getClass();
                try {
                    if (bVar.m()) {
                        objInflate = (View) bVar.f6553c;
                    } else if (zBooleanValue2 && (viewStub = (ViewStub) bVar.f6552a) != null) {
                        objInflate = viewStub.inflate();
                    }
                    break;
                } catch (Exception unused) {
                }
                if (zBooleanValue2 && objInflate != null) {
                    View view = ((i0) landingCollectionFragment.t1()).I.f10142e;
                    view.getClass();
                    view.post(new in.swiggy.android.commonsui.bindingadapters.b(21, landingCollectionFragment, view));
                }
                return objInflate;
            case 6:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                int i9 = LandingCollectionFragment.X1;
                androidx.compose.runtime.internal.b bVar2 = ((i0) landingCollectionFragment.t1()).I.y;
                bVar2.getClass();
                try {
                    if (bVar2.m()) {
                        objInflate = (View) bVar2.f6553c;
                    } else if (zBooleanValue3 && (viewStub2 = (ViewStub) bVar2.f6552a) != null) {
                        objInflate = viewStub2.inflate();
                    }
                    break;
                } catch (Exception unused2) {
                }
                return objInflate;
            case 7:
                h hVar = (h) obj;
                int i10 = LandingCollectionFragment.X1;
                hVar.getClass();
                if (hVar instanceof h) {
                    CTA cta = hVar.f49596a;
                    if (hVar.a()) {
                        androidx.camera.core.c.u(((u) landingCollectionFragment.u1()).I(), cta.getType(), cta.getLink(), new e(landingCollectionFragment, c2 == true ? 1 : 0));
                    }
                }
                return Unit.f87273a;
            default:
                p pVar = (p) obj;
                int i11 = LandingCollectionFragment.X1;
                if (pVar != null) {
                    String string = pVar.f61698a;
                    if (string == null) {
                        string = landingCollectionFragment.getString(m.aip_restaurant_closing_default_message);
                        string.getClass();
                    }
                    objInflate = new in.swiggy.android.composer.feature.restaurantclosing.b(string, pVar.b);
                }
                ((w2) landingCollectionFragment.T1).setValue(objInflate);
                in.swiggy.android.foodcart.partialcart.c cVar = landingCollectionFragment.U1;
                if (cVar != null) {
                    cVar.d(pVar != null);
                }
                return Unit.f87273a;
        }
    }
}
