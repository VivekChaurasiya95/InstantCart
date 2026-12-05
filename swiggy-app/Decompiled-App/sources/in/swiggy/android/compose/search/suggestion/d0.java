package in.swiggy.android.compose.search.suggestion;

import in.swiggy.android.commonapp.search.compose.suggestion.e0;
import in.swiggy.android.commonapp.search.compose.suggestion.f0;
import in.swiggy.android.dagger.w9;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f37569a;
    public final f0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w9 f37570c;

    public d0(e0 e0Var, f0 f0Var, w9 w9Var) {
        e0Var.getClass();
        f0Var.getClass();
        w9Var.getClass();
        this.f37569a = e0Var;
        this.b = f0Var;
        this.f37570c = w9Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, String str2, String str3, ContinuationImpl continuationImpl) {
        VoiceSearchQueryClassifier$isAiQuery$1 voiceSearchQueryClassifier$isAiQuery$1;
        if (continuationImpl instanceof VoiceSearchQueryClassifier$isAiQuery$1) {
            voiceSearchQueryClassifier$isAiQuery$1 = (VoiceSearchQueryClassifier$isAiQuery$1) continuationImpl;
            int i2 = voiceSearchQueryClassifier$isAiQuery$1.f37548c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                voiceSearchQueryClassifier$isAiQuery$1.f37548c = i2 - Integer.MIN_VALUE;
            } else {
                voiceSearchQueryClassifier$isAiQuery$1 = new VoiceSearchQueryClassifier$isAiQuery$1(this, continuationImpl);
            }
        } else {
            voiceSearchQueryClassifier$isAiQuery$1 = new VoiceSearchQueryClassifier$isAiQuery$1(this, continuationImpl);
        }
        Object objH = voiceSearchQueryClassifier$isAiQuery$1.f37547a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = voiceSearchQueryClassifier$isAiQuery$1.f37548c;
        if (i3 == 0) {
            kotlin.l.b(objH);
            VoiceSearchQueryClassifier$isAiQuery$2 voiceSearchQueryClassifier$isAiQuery$2 = new VoiceSearchQueryClassifier$isAiQuery$2(this, str, str2, str3, null);
            voiceSearchQueryClassifier$isAiQuery$1.f37548c = 1;
            objH = kotlinx.coroutines.f0.h(3000L, voiceSearchQueryClassifier$isAiQuery$2, voiceSearchQueryClassifier$isAiQuery$1);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objH);
        }
        Boolean bool = (Boolean) objH;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }
}
