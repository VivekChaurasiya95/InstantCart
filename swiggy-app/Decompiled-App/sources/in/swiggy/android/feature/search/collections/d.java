package in.swiggy.android.feature.search.collections;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50201a = 0;
    public final /* synthetic */ in.swiggy.android.tejas.feature.listing.collection.model.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f50202c;

    public /* synthetic */ d(f fVar, in.swiggy.android.tejas.feature.listing.collection.model.f fVar2) {
        this.f50202c = fVar;
        this.b = fVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f50201a;
        f fVar = this.f50202c;
        in.swiggy.android.tejas.feature.listing.collection.model.f fVar2 = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(fVar.a().f50208g && fVar2.a().c() != null);
            default:
                Lazy lazy = fVar.f50213f;
                String strB = fVar2.a().b();
                if (strB == null) {
                    return null;
                }
                in.swiggy.android.commons.utils.contextservice.c cVar = fVar.f50210c;
                if (cVar != null) {
                    return in.swiggy.android.commons.utils.contextservice.c.f(cVar, ((Number) lazy.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), strB, null, fVar.f50216i, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                }
                Intrinsics.l("contextService");
                throw null;
        }
    }

    public /* synthetic */ d(in.swiggy.android.tejas.feature.listing.collection.model.f fVar, f fVar2) {
        this.b = fVar;
        this.f50202c = fVar2;
    }
}
