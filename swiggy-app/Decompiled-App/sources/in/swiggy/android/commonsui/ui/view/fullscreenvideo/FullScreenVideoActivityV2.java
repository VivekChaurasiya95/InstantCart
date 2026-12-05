package in.swiggy.android.commonsui.ui.view.fullscreenvideo;

import android.content.Intent;
import android.os.Bundle;
import in.swiggy.android.blpathways.databinding.d;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.commonsui.ui.arch.c;
import in.swiggy.android.commonsui.ui.l;
import in.swiggy.android.menu.header.s;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002"}, d2 = {"Lin/swiggy/android/commonsui/ui/view/fullscreenvideo/FullScreenVideoActivityV2;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/commonsui/ui/view/fullscreenvideo/b;", "Lin/swiggy/android/blpathways/databinding/d;", "", "<init>", "()V", "Lin/swiggy/android/commonsui/ui/view/fullscreenvideo/a;", "args", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FullScreenVideoActivityV2 extends BaseMvvmActivity<b, d> {
    public static final /* synthetic */ int v = 0;

    public FullScreenVideoActivityV2() {
        super(l.full_screen_video_activity, q.a(b.class));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if ((intent != null ? intent.getExtras() : null) == null) {
            finish();
            return;
        }
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(q.a(a.class), new com.example.widget_inline_filters.databinding.b(this, 22));
        int i2 = getResources().getConfiguration().orientation;
        int i3 = !((a) aVar.getF87262a()).a() ? 1 : 0;
        if (i2 != i3) {
            setRequestedOrientation(i3);
        }
        s.d(this, new c(this, 4));
    }
}
