package in.swiggy.android.reels.fragment;

import android.os.Bundle;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.pnrscan_kit.l;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62454a;
    public final /* synthetic */ e b;

    public /* synthetic */ c(e eVar, int i2) {
        this.f62454a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f62454a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                eVar.Z3();
                return Unit.f87273a;
            case 1:
                eVar.R3(((Boolean) eVar.y.getF87262a()).booleanValue() ? in.swiggy.android.reels.model.b.f62467a : in.swiggy.android.reels.model.a.f62466a);
                return Unit.f87273a;
            case 2:
                f fVarA = q.a(ReelListingEntity.class);
                Bundle bundle = eVar.f57508a;
                return p0.e(new Pair(fVarA, Intrinsics.e(bundle != null ? bundle.getString("business_line") : null, "BUSINESS_LINE_REGULAR") ? WidgetVariant.BUSINESS_LINE_REGULAR : WidgetVariant.BUSINESS_LINE_DINEOUT));
            case 3:
                in.swiggy.android.pagination.d dVar = new in.swiggy.android.pagination.d(eVar.R, BusinessLine.Food, new l(2), new l(3), null);
                dagger.b bVar = eVar.O;
                if (bVar != null) {
                    bVar.injectMembers(dVar);
                    return dVar;
                }
                Intrinsics.l("paginationDelegateMembersinjector");
                throw null;
            default:
                Bundle bundle2 = eVar.f57508a;
                return Boolean.valueOf(bundle2 != null ? bundle2.getBoolean("is_shown_with_bottom_bar") : false);
        }
    }
}
