package in.swiggy.android.mvvm.viewmodels.address;

import android.os.Looper;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import com.google.gson.JsonObject;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.voiceDirections.eventsData.VoiceDirectionsBaseAnalyticsData;
import in.swiggy.android.tejas.feature.voiceDirections.eventsData.VoiceDirectionsDetailAnalyticsData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.address.DirectionsToReachBottomDialogViewModel$fireUpdateInstructionsRequest$3", f = "DirectionsToReachBottomDialogViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/address/model/a;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class DirectionsToReachBottomDialogViewModel$fireUpdateInstructionsRequest$3 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f58016a;
    public final /* synthetic */ boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DirectionsToReachBottomDialogViewModel$fireUpdateInstructionsRequest$3(g gVar, boolean z, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f58016a = gVar;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new DirectionsToReachBottomDialogViewModel$fireUpdateInstructionsRequest$3(this.f58016a, this.b, (kotlin.coroutines.d) obj3).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Address address;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        g gVar = this.f58016a;
        ObservableField observableField = gVar.f58045i;
        gVar.q.f(false);
        if (gVar.p && (address = gVar.t) != null) {
            address.K0((String) observableField.b);
        }
        k kVarW3 = gVar.W3();
        Address address2 = gVar.t;
        String id = address2 != null ? address2.getId() : null;
        String str = gVar.n;
        String str2 = (String) observableField.b;
        Boolean boolValueOf = Boolean.valueOf(gVar.p);
        String str3 = kVarW3.f58057g;
        boolean z = kVarW3.S;
        VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData = kVarW3.s;
        if (z) {
            voiceDirectionsDetailAnalyticsData.e("cart-half-card", String.valueOf(z), id, str, str2, boolValueOf);
        } else {
            voiceDirectionsDetailAnalyticsData.e("", String.valueOf(z), id, "", str2, boolValueOf);
        }
        JsonObject jsonObject = new JsonObject();
        String str4 = kVarW3.n;
        jsonObject.addProperty("source", str4);
        String string = jsonObject.toString();
        string.getClass();
        r rVar = t.f32023a;
        VoiceDirectionsBaseAnalyticsData voiceDirectionsBaseAnalyticsData = kVarW3.f58054d;
        r rVar2 = t.f32023a;
        rVar2.getClass();
        String strD = rVar2.d(VoiceDirectionsBaseAnalyticsData.INSTANCE.serializer(), voiceDirectionsBaseAnalyticsData);
        in.swiggy.android.analytics.interfaces.a aVarT3 = kVarW3.T3();
        str3.getClass();
        str4.getClass();
        aVarT3.d(str4.equals("dash") ? aVarT3.i(str3, "save-address-details", string, "-", strD, androidx.compose.ui.unit.a.q("screen_source", "dash")) : aVarT3.i(str3, "save-address-details", string, "-", strD, androidx.compose.ui.unit.a.q("screen_source", "food")));
        if (this.b) {
            MutableLiveData mutableLiveData = gVar.f58049m;
            String str5 = gVar.n;
            if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                if (mutableLiveData != null) {
                    mutableLiveData.setValue(str5);
                }
            } else if (mutableLiveData != null) {
                mutableLiveData.postValue(str5);
            }
        } else {
            gVar.o = false;
            Function2 function2 = gVar.u;
            if (function2 != null) {
                function2.invoke(Boolean.TRUE, String.valueOf(observableField.b));
            }
        }
        return Unit.f87273a;
    }
}
