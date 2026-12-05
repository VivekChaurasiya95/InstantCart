package com.google.maps.android.compose;

import androidx.compose.runtime.g0;
import androidx.compose.runtime.w2;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MarkerKt$MarkerImpl$5 extends Lambda implements Function0<u> {
    public final /* synthetic */ m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.q f23355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f23356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f23357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f23358f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function1 f23359g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f23360h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f23361i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f23362j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.maps.model.b f23363k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f23364l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f23365m;
    public final /* synthetic */ float n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkerKt$MarkerImpl$5(m mVar, g0 g0Var, v vVar, Function1 function1, Function1 function2, Function1 function3, Function1 function4, float f2, long j2, com.google.android.gms.maps.model.b bVar, long j3, boolean z, float f3) {
        super(0);
        this.b = mVar;
        this.f23355c = g0Var;
        this.f23356d = vVar;
        this.f23357e = function1;
        this.f23358f = function2;
        this.f23359g = function3;
        this.f23360h = function4;
        this.f23361i = f2;
        this.f23362j = j2;
        this.f23363k = bVar;
        this.f23364l = j3;
        this.f23365m = z;
        this.n = f3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        com.google.android.gms.maps.g gVar;
        m mVar = this.b;
        if (mVar != null && (gVar = mVar.f23411d) != null) {
            MarkerOptions markerOptions = new MarkerOptions();
            markerOptions.f21247m = this.f23361i;
            long j2 = this.f23362j;
            float fD = androidx.compose.ui.geometry.b.d(j2);
            float fE = androidx.compose.ui.geometry.b.e(j2);
            markerOptions.f21239e = fD;
            markerOptions.f21240f = fE;
            markerOptions.f21241g = false;
            markerOptions.f21243i = false;
            markerOptions.f21238d = this.f23363k;
            long j3 = this.f23364l;
            float fD2 = androidx.compose.ui.geometry.b.d(j3);
            float fE2 = androidx.compose.ui.geometry.b.e(j3);
            markerOptions.f21245k = fD2;
            markerOptions.f21246l = fE2;
            markerOptions.x1((LatLng) ((w2) this.f23356d.f23447a).getValue());
            markerOptions.f21244j = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            markerOptions.f21237c = null;
            markerOptions.b = null;
            markerOptions.f21242h = this.f23365m;
            markerOptions.n = this.n;
            com.google.android.gms.maps.model.e eVarB = gVar.b(markerOptions);
            if (eVarB != null) {
                eVarB.g(null);
                return new u(this.f23355c, eVarB, this.f23356d, this.f23357e, this.f23358f, this.f23359g, this.f23360h);
            }
        }
        defpackage.e.f("Error adding marker");
        return null;
    }
}
