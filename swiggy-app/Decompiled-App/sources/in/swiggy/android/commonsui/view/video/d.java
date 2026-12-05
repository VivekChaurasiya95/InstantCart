package in.swiggy.android.commonsui.view.video;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32993a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f32993a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f32993a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                return ExoPlayerVideoViewHandler.startTimer$lambda$0((ExoPlayerVideoViewHandler) obj2, (Long) obj);
            case 1:
                return ExoPlayerVideoViewHandler.setExoPlayerCustomVideoModel$lambda$0((ExoPlayerVideoViewHandler) obj2, (ObservableBoolean) obj);
            default:
                return ExoPlayerHandler._init_$lambda$0((ExoPlayerHandler) obj2, (ObservableField) obj);
        }
    }
}
