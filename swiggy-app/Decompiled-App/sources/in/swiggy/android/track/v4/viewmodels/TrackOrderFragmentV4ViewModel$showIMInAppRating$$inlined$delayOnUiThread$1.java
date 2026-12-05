package in.swiggy.android.track.v4.viewmodels;

import android.content.SharedPreferences;
import in.swiggy.android.apputils.IMRatingManager$IMRatingAction;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackOrderFragmentV4ViewModel$showIMInAppRating$$inlined$delayOnUiThread$1", f = "TrackOrderFragmentV4ViewModel.kt", l = {138}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class TrackOrderFragmentV4ViewModel$showIMInAppRating$$inlined$delayOnUiThread$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67428a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f67429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f67430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f67431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ IMRatingManager$IMRatingAction f67432f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackOrderFragmentV4ViewModel$showIMInAppRating$$inlined$delayOnUiThread$1(long j2, kotlin.coroutines.d dVar, p pVar, SharedPreferences sharedPreferences, IMRatingManager$IMRatingAction iMRatingManager$IMRatingAction) {
        super(2, dVar);
        this.f67429c = j2;
        this.f67430d = pVar;
        this.f67431e = sharedPreferences;
        this.f67432f = iMRatingManager$IMRatingAction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackOrderFragmentV4ViewModel$showIMInAppRating$$inlined$delayOnUiThread$1 trackOrderFragmentV4ViewModel$showIMInAppRating$$inlined$delayOnUiThread$1 = new TrackOrderFragmentV4ViewModel$showIMInAppRating$$inlined$delayOnUiThread$1(this.f67429c, dVar, this.f67430d, this.f67431e, this.f67432f);
        trackOrderFragmentV4ViewModel$showIMInAppRating$$inlined$delayOnUiThread$1.b = obj;
        return trackOrderFragmentV4ViewModel$showIMInAppRating$$inlined$delayOnUiThread$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackOrderFragmentV4ViewModel$showIMInAppRating$$inlined$delayOnUiThread$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67428a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            long millis = TimeUnit.SECONDS.toMillis(this.f67429c);
            this.b = d0Var;
            this.f67428a = 1;
            if (kotlinx.coroutines.n.l(millis, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        p pVar = this.f67430d;
        if (!com.facebook.appevents.j.O(pVar.f67602g.getValue("android_im_rating_config_kill_switch"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
            SharedPreferences sharedPreferences = this.f67431e;
            if (Intrinsics.e(sharedPreferences.getString("im_pending_rating_action", null), this.f67432f.name())) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.remove("im_pending_rating_action");
                editorEdit.apply();
                pVar.b2.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.track.v4.navigation.j.f66876a));
            }
        }
        return Unit.f87273a;
    }
}
