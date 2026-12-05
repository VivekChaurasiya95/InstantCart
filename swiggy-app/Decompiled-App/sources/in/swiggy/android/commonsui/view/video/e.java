package in.swiggy.android.commonsui.view.video;

import com.google.android.exoplayer2.upstream.i;
import com.google.android.exoplayer2.upstream.j;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements io.reactivex.functions.b, i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32994a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f32994a = i2;
        this.b = obj;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f32994a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((d) obj2).invoke(obj);
                break;
            default:
                ((in.swiggy.android.commonsui.ui.arch.b) obj2).invoke(obj);
                break;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.i
    public j createDataSource() {
        return ExoPlayerVideoViewHandler.prepareMediaIfNeeded$lambda$1((ExoPlayerVideoViewHandler) this.b);
    }
}
