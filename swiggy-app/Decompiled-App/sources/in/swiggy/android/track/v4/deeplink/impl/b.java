package in.swiggy.android.track.v4.deeplink.impl;

import android.os.Parcelable;
import com.squareup.wire.AnyMessage;
import in.swiggy.android.commons.utils.g0;
import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import in.swiggy.android.tejas.feature.edm.model.RatingSource;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.track.v4.deeplink.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.track.v4.service.d f66794a;

    @Override // in.swiggy.android.track.v4.deeplink.a
    public final void a(g0 g0Var, AnyMessage anyMessage, Parcelable parcelable) {
        HttpUrl httpUrl = g0Var.b;
        String strQueryParameter = httpUrl != null ? httpUrl.queryParameter("rate") : null;
        Integer numValueOf = strQueryParameter != null ? Integer.valueOf(Integer.parseInt(strQueryParameter)) : null;
        String strQueryParameter2 = httpUrl != null ? httpUrl.queryParameter("businessLine") : null;
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            in.swiggy.android.track.v4.service.d dVar = this.f66794a;
            if (dVar == null) {
                Intrinsics.l("trackActivityService");
                throw null;
            }
            EdmRatingType.Companion companion = EdmRatingType.INSTANCE;
            EdmRatingType edmRatingType = EdmRatingType.delivery;
            RatingSource ratingSource = RatingSource.TRACK;
            companion.getClass();
            EdmRatingType.Companion.a(edmRatingType, ratingSource);
            dVar.a(edmRatingType, iIntValue, strQueryParameter2);
        }
    }

    @Override // in.swiggy.android.track.v4.deeplink.a
    public final boolean b(g0 g0Var) {
        ArrayList arrayList = g0Var.f31973d;
        return in.swiggy.android.feature.egregiouscart.d.s0(arrayList) && Intrinsics.e(arrayList.get(1), "delivery-rating");
    }
}
