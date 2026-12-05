package in.swiggy.android.imshoppinglist.viewmodels;

import android.content.SharedPreferences;
import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.imCart.y;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53386a;
    public final /* synthetic */ i b;

    public /* synthetic */ g(i iVar, int i2) {
        this.f53386a = i2;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f53386a;
        i iVar = this.b;
        switch (i2) {
            case 0:
                return kotlinx.coroutines.flow.i.r(iVar.f53390f.A());
            case 1:
                return kotlinx.coroutines.flow.i.r(iVar.f53390f.t());
            case 2:
                return kotlinx.coroutines.flow.i.r(iVar.f53390f.O());
            case 3:
                IFeatureFlags iFeatureFlags = iVar.t;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                if (value == null) {
                    value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                }
                return Boolean.valueOf(j.O(value, false));
            case 4:
                return new in.swiggy.android.listingkit.f(iVar.B, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, BusinessLine.Instamart, iVar.f53393i, ((Boolean) iVar.N.getF87262a()).booleanValue(), 62);
            case 5:
                y yVar = iVar.f53390f;
                k kVar = iVar.f53391g;
                SharedPreferences sharedPreferences = iVar.f53392h;
                yVar.getClass();
                sharedPreferences.getClass();
                return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
            default:
                return iVar.y;
        }
    }
}
