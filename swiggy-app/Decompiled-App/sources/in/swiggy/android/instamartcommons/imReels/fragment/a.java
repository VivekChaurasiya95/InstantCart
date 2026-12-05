package in.swiggy.android.instamartcommons.imReels.fragment;

import com.google.android.exoplayer2.PlaybackException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImReelsFragment f55156a;

    public /* synthetic */ a(ImReelsFragment imReelsFragment) {
        this.f55156a = imReelsFragment;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        ((Integer) obj).getClass();
        String str = (String) obj2;
        String str2 = (String) obj3;
        PlaybackException playbackException = (PlaybackException) obj4;
        f fVar = ImReelsFragment.b2;
        str.getClass();
        str2.getClass();
        playbackException.getClass();
        int i2 = playbackException.f16843a;
        String strA = playbackException.a();
        String strValueOf = String.valueOf(playbackException.getMessage());
        dagger.a aVar = this.f55156a.p1;
        if (aVar == null) {
            Intrinsics.l("newRelic");
            throw null;
        }
        Object obj5 = aVar.get();
        obj5.getClass();
        in.swiggy.android.commonsFeature.utils.b.b(i2, strA, strValueOf, str, (in.swiggy.android.analytics.newrelic.b) obj5, str2);
        in.swiggy.android.commonsFeature.utils.b.a(playbackException.f16843a, playbackException.a(), String.valueOf(playbackException.getMessage()), str, str2);
        return Unit.f87273a;
    }
}
