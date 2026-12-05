package in.swiggy.android.discovery.usecases;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class r implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42955a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r(Object obj, int i2) {
        this.f42955a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f42955a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                s sVar = (s) obj;
                kotlinx.serialization.json.r rVarA = kotlinx.serialization.json.s.a(new in.swiggy.android.discovery.pageviewmodels.z(5));
                try {
                    String value = sVar.f42958a.getValue("quicks_empty_state_config");
                    if (value == null) {
                        value = "{ \"title\": \"Uh Oh! You don’t have any food orders\", \"subtitle\": \"Order now to avail great discounts!\", \"ctaText\": \"Order Now\", \"ctaDeeplink\": \"swiggy://restaurantList\", \"imageId\": \"quicks/Bowl.avif\"}";
                    }
                    return (in.swiggy.android.discovery.quicksconfig.c) rVarA.b(value, in.swiggy.android.discovery.quicksconfig.c.Companion.serializer());
                } catch (Exception unused) {
                    return (in.swiggy.android.discovery.quicksconfig.c) rVarA.b("{ \"title\": \"Uh Oh! You don’t have any food orders\", \"subtitle\": \"Order now to avail great discounts!\", \"ctaText\": \"Order Now\", \"ctaDeeplink\": \"swiggy://restaurantList\", \"imageId\": \"quicks/Bowl.avif\"}", in.swiggy.android.discovery.quicksconfig.c.Companion.serializer());
                }
            case 1:
                return ((q0) obj).f42947d.s();
            case 2:
                b1 b1Var = (b1) obj;
                return new in.swiggy.android.instamart.imapplauncher.d(b1Var.f42772c, b1Var.f42775f, b1Var.b, b1Var.f42774e);
            default:
                in.swiggy.android.discovery.services.i iVar = ((i1) obj).f42855k;
                if (iVar != null) {
                    iVar.invoke();
                }
                return Unit.f87273a;
        }
    }
}
