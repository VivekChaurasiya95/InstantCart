package in.swiggy.android.mvvm.viewmodels.address;

import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.voiceDirections.eventsData.VoiceDirectionsBaseAnalyticsData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58037a;
    public final /* synthetic */ g b;

    public /* synthetic */ d(g gVar, int i2) {
        this.f58037a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f58037a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                gVar.W3().O3();
                MutableLiveData mutableLiveData = gVar.f58044h;
                Boolean bool = Boolean.FALSE;
                if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                    if (mutableLiveData != null) {
                        mutableLiveData.setValue(bool);
                    }
                } else if (mutableLiveData != null) {
                    mutableLiveData.postValue(bool);
                }
                k kVarW3 = gVar.W3();
                VoiceDirectionsBaseAnalyticsData voiceDirectionsBaseAnalyticsData = gVar.w;
                kVarW3.getClass();
                voiceDirectionsBaseAnalyticsData.getClass();
                r rVar = t.f32023a;
                rVar.getClass();
                in.swiggy.android.utils.c.e("directions-to-reach-popup", "close-popup", rVar.d(VoiceDirectionsBaseAnalyticsData.INSTANCE.serializer(), voiceDirectionsBaseAnalyticsData), kVarW3.n, kVarW3.T3());
                return Unit.f87273a;
            case 1:
                VoiceDirectionsBaseAnalyticsData voiceDirectionsBaseAnalyticsData2 = gVar.w;
                in.swiggy.android.mvvm.services.k kVarT = gVar.f58040d.t();
                String str = gVar.s;
                if (StringsKt.T(str)) {
                    str = "directions-to-reach-popup";
                }
                Address address = gVar.t;
                return new k(voiceDirectionsBaseAnalyticsData2, kVarT, str, address != null ? address.getVoiceDirectionsUri() : null, ((in.swiggy.android.dependencyconfig.d) gVar.S3()).a(), gVar.v, gVar.z, gVar.A, gVar.f58042f);
            case 2:
                if (gVar.o || gVar.p) {
                    gVar.R3(true);
                } else {
                    MutableLiveData mutableLiveData2 = gVar.f58044h;
                    Boolean bool2 = Boolean.FALSE;
                    if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                        if (mutableLiveData2 != null) {
                            mutableLiveData2.setValue(bool2);
                        }
                    } else if (mutableLiveData2 != null) {
                        mutableLiveData2.postValue(bool2);
                    }
                }
                return Unit.f87273a;
            default:
                gVar.f58047k.setValue(3);
                k kVarW4 = gVar.W3();
                VoiceDirectionsBaseAnalyticsData voiceDirectionsBaseAnalyticsData3 = gVar.w;
                kVarW4.getClass();
                voiceDirectionsBaseAnalyticsData3.getClass();
                r rVar2 = t.f32023a;
                rVar2.getClass();
                in.swiggy.android.utils.c.e("directions-to-reach-popup", "show-address", rVar2.d(VoiceDirectionsBaseAnalyticsData.INSTANCE.serializer(), voiceDirectionsBaseAnalyticsData3), kVarW4.n, kVarW4.T3());
                return Unit.f87273a;
        }
    }
}
