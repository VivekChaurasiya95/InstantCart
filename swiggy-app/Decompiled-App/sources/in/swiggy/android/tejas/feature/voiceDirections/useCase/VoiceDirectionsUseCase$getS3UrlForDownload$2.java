package in.swiggy.android.tejas.feature.voiceDirections.useCase;

import defpackage.e;
import in.swiggy.android.tejas.commons.error.r;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.voiceDirections.model.b;
import in.swiggy.android.tejas.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.tejas.feature.voiceDirections.useCase.VoiceDirectionsUseCase$getS3UrlForDownload$2", f = "VoiceDirectionsUseCase.kt", l = {40, 38, 46}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/voiceDirections/model/c;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class VoiceDirectionsUseCase$getS3UrlForDownload$2 extends SuspendLambda implements Function2<h, d<? super Unit>, Object> {
    final /* synthetic */ b $getS3FileDownloadRequestData;
    final /* synthetic */ String $tId;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceDirectionsUseCase$getS3UrlForDownload$2(a aVar, String str, b bVar, d dVar) {
        super(2, dVar);
        this.this$0 = aVar;
        this.$tId = str;
        this.$getS3FileDownloadRequestData = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        VoiceDirectionsUseCase$getS3UrlForDownload$2 voiceDirectionsUseCase$getS3UrlForDownload$2 = new VoiceDirectionsUseCase$getS3UrlForDownload$2(this.this$0, this.$tId, this.$getS3FileDownloadRequestData, dVar);
        voiceDirectionsUseCase$getS3UrlForDownload$2.L$0 = obj;
        return voiceDirectionsUseCase$getS3UrlForDownload$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoiceDirectionsUseCase$getS3UrlForDownload$2) create((h) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
    
        if (r2.emit(r5, r8) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
    
        if (r0.emit(r9, r8) == r1) goto L27;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        h hVar;
        h hVar2 = (h) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    hVar = (h) this.L$1;
                    l.b(obj);
                } else if (i2 == 2) {
                    l.b(obj);
                } else {
                    if (i2 != 3) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                return Unit.f87273a;
            }
            l.b(obj);
            in.swiggy.android.tejas.feature.voiceDirections.repository.a aVar = this.this$0.voiceDirectionsRepository;
            String str = this.$tId;
            b bVar = this.$getS3FileDownloadRequestData;
            this.L$0 = hVar2;
            this.L$1 = hVar2;
            this.label = 1;
            obj = ((in.swiggy.android.tejas.feature.voiceDirections.repository.b) aVar).b(str, bVar, this);
            if (obj != coroutineSingletons) {
                hVar = hVar2;
            }
            return coroutineSingletons;
            in.swiggy.android.tejas.h hVar3 = new in.swiggy.android.tejas.h(6, (Integer) null, obj);
            this.L$0 = hVar2;
            this.L$1 = null;
            this.label = 2;
        } catch (Exception e2) {
            g gVarA = f.a.a(f.Companion, new r(e2.getMessage(), e2.getCause()), null, null, 30);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 3;
        }
    }
}
