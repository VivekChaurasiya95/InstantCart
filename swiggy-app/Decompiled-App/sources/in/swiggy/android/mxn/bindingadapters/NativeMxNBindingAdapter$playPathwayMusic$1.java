package in.swiggy.android.mxn.bindingadapters;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.bindingadapters.NativeMxNBindingAdapter$playPathwayMusic$1", f = "NativeMxNBindingAdapter.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class NativeMxNBindingAdapter$playPathwayMusic$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f58289a;
    public final /* synthetic */ Ref$ObjectRef b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeMxNBindingAdapter$playPathwayMusic$1(Context context, Ref$ObjectRef ref$ObjectRef, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f58289a = context;
        this.b = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new NativeMxNBindingAdapter$playPathwayMusic$1(this.f58289a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NativeMxNBindingAdapter$playPathwayMusic$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        final Ref$ObjectRef ref$ObjectRefZ = defpackage.w.z(obj);
        MediaPlayer mediaPlayerCreate = MediaPlayer.create(this.f58289a, Uri.parse("https://instamart-media-assets.swiggy.com/kirti/PathwayOnboardingBell.wav"));
        ref$ObjectRefZ.f87429a = mediaPlayerCreate;
        if (mediaPlayerCreate != null) {
            final Ref$ObjectRef ref$ObjectRef = this.b;
            mediaPlayerCreate.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: in.swiggy.android.mxn.bindingadapters.s
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRefZ;
                    MediaPlayer mediaPlayer2 = (MediaPlayer) ref$ObjectRef2.f87429a;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.release();
                    }
                    ref$ObjectRef2.f87429a = null;
                    g1 g1Var = (g1) ref$ObjectRef.f87429a;
                    if (g1Var != null) {
                        g1Var.e(null);
                    }
                }
            });
        }
        MediaPlayer mediaPlayer = (MediaPlayer) ref$ObjectRefZ.f87429a;
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
        return Unit.f87273a;
    }
}
