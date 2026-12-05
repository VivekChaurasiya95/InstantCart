package in.swiggy.android.mvvm.viewmodels.address;

import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import in.swiggy.android.commonapp.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.address.VoiceDirectionsViewModel$getS3UrlForFileDownloadFromServer$1", f = "VoiceDirectionsViewModel.kt", l = {271}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VoiceDirectionsViewModel$getS3UrlForFileDownloadFromServer$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58018a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f58019c;

    /* JADX INFO: renamed from: in.swiggy.android.mvvm.viewmodels.address.VoiceDirectionsViewModel$getS3UrlForFileDownloadFromServer$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.address.VoiceDirectionsViewModel$getS3UrlForFileDownloadFromServer$1$1", f = "VoiceDirectionsViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/voiceDirections/model/c;", "it", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f58020a;
        public final /* synthetic */ k b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(k kVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f58020a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f58020a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            boolean z = fVar instanceof in.swiggy.android.tejas.h;
            k kVar = this.b;
            if (z) {
                in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
                String url = ((in.swiggy.android.tejas.feature.voiceDirections.model.c) hVar.c()).getUrl();
                if (url == null || url.length() == 0) {
                    kVar.t.f(VoiceDirectionsUIState.RECORD_AUDIO);
                } else {
                    n.w(ViewModelKt.getViewModelScope(kVar), null, null, new VoiceDirectionsViewModel$downloadFileFromServer$1(kVar, ((in.swiggy.android.tejas.feature.voiceDirections.model.c) hVar.c()).getUrl(), null), 3);
                }
            } else {
                if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                    p.j();
                    return null;
                }
                String strB = ((in.swiggy.android.tejas.g) fVar).b();
                kVar.u.f(true);
                ObservableField observableField = kVar.w;
                if (strB == null) {
                    strB = kVar.f58056f.getString(m.string_error_playing_audio);
                }
                observableField.f(strB);
                kVar.v.f(false);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceDirectionsViewModel$getS3UrlForFileDownloadFromServer$1(k kVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
        this.f58019c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VoiceDirectionsViewModel$getS3UrlForFileDownloadFromServer$1(this.b, this.f58019c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoiceDirectionsViewModel$getS3UrlForFileDownloadFromServer$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f58018a;
        k kVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.tejas.feature.voiceDirections.useCase.a aVar = kVar.T;
            if (aVar == null) {
                Intrinsics.l("voiceDirectionsUseCase");
                throw null;
            }
            in.swiggy.android.repositories.interfaces.a aVar2 = kVar.V;
            if (aVar2 == null) {
                Intrinsics.l("mUser");
                throw null;
            }
            String strK = ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).K();
            strK.getClass();
            in.swiggy.android.tejas.feature.voiceDirections.model.b bVar = new in.swiggy.android.tejas.feature.voiceDirections.model.b(this.f58019c, 1);
            this.f58018a = 1;
            obj = aVar.b(strK, bVar);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        kotlinx.coroutines.flow.i.o(new q((kotlinx.coroutines.flow.g) obj, new AnonymousClass1(kVar, null), 3), ViewModelKt.getViewModelScope(kVar));
        return Unit.f87273a;
    }
}
