package in.swiggy.address.formV2.statemanagers;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.address.formV2.statemanagers.common.x;
import in.swiggy.address.formV2.statemanagers.common.y;
import in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceRecordingState;
import in.swiggy.android.addresskit.models.AddressFormConfig;
import in.swiggy.android.commons.utils.s;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.flow.z;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Address f28001a;
    public final AddressFormConfig b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.address.formV2.statemanagers.voiceDirections.a f28002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f28003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.address.formV2.analytics.b f28004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0 f28005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f28006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f28007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u1 f28008i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u1 f28009j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public u1 f28010k;

    public e(Address address, AddressFormConfig addressFormConfig, in.swiggy.address.formV2.statemanagers.voiceDirections.a aVar, s sVar, in.swiggy.address.formV2.analytics.b bVar) {
        address.getClass();
        addressFormConfig.getClass();
        this.f28001a = address;
        this.b = addressFormConfig;
        this.f28002c = aVar;
        this.f28003d = sVar;
        this.f28004e = bVar;
        String directionsToReach = address.getDirectionsToReach();
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new in.swiggy.address.formV2.statemanagers.common.a(100, 472, directionsToReach == null ? "" : directionsToReach, "Instructions to reach"));
        this.f28005f = q0VarA;
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(Boolean.TRUE);
        this.f28006g = q0VarA2;
        in.swiggy.address.formV2.statemanagers.voiceDirections.f fVar = (in.swiggy.address.formV2.statemanagers.voiceDirections.f) aVar;
        this.f28007h = new c(kotlinx.coroutines.flow.i.d(q0VarA), kotlinx.coroutines.flow.i.d(q0VarA2), fVar.t, fVar.u, fVar.w, new z((kotlinx.coroutines.flow.g) q0VarA, (kotlinx.coroutines.flow.g) fVar.t, (kotlin.jvm.functions.c) new DirectionsStateManager$_isValidState$1(3, null)));
    }

    public static com.facebook.appevents.ml.g N3(String str) {
        String str2;
        int i2 = 0;
        if (str.length() <= 100) {
            int length = str.length();
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    if (!in.swiggy.address.formV2.utils.a.f28364a.f(str)) {
                        break;
                    }
                    return y.f27998a;
                }
                Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(str.charAt(i3));
                if (Intrinsics.e(unicodeBlockOf, Character.UnicodeBlock.EMOTICONS) || Intrinsics.e(unicodeBlockOf, Character.UnicodeBlock.HIGH_SURROGATES)) {
                    break;
                }
                i3++;
            }
        }
        if (str.length() <= 100) {
            int length2 = str.length();
            while (true) {
                if (i2 >= length2) {
                    if (!in.swiggy.address.formV2.utils.a.f28364a.f(str)) {
                        break;
                    }
                    str2 = "Invalid directions";
                    break;
                }
                Character.UnicodeBlock unicodeBlockOf2 = Character.UnicodeBlock.of(str.charAt(i2));
                if (!Intrinsics.e(unicodeBlockOf2, Character.UnicodeBlock.EMOTICONS) && !Intrinsics.e(unicodeBlockOf2, Character.UnicodeBlock.HIGH_SURROGATES)) {
                    i2++;
                }
                str2 = "Only alphabets, numbers and , - ' / ( ) # are allowed";
                break;
            }
        } else {
            str2 = "Max 100 characters allowed.";
        }
        return new x(str2);
    }

    public final void J3() {
        u1 u1Var = this.f28009j;
        if (u1Var != null) {
            u1Var.e(null);
        }
        u1 u1Var2 = this.f28010k;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
    }

    public final void K3() {
        String voiceDirectionsUri = this.f28001a.getVoiceDirectionsUri();
        if (voiceDirectionsUri != null) {
            if (voiceDirectionsUri.length() == 0) {
                voiceDirectionsUri = null;
            }
            if (voiceDirectionsUri != null) {
                u1 u1Var = this.f28008i;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                this.f28008i = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), this.f28003d.R0(), null, new DirectionsStateManager$downloadVoice$2$1(this, voiceDirectionsUri, null), 2);
            }
        }
    }

    public final void L3() {
        if (this.f28007h.f27957c.getValue() == VoiceRecordingState.PLAYING) {
            return;
        }
        J3();
        this.f28010k = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), this.f28003d.R0(), null, new DirectionsStateManager$startPlayback$1(this, null), 2);
    }

    public final void M3() {
        if (this.f28007h.f27957c.getValue() == VoiceRecordingState.RECORDING) {
            return;
        }
        J3();
        this.f28009j = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), this.f28003d.R0(), null, new DirectionsStateManager$startRecording$1(this, null), 2);
    }
}
