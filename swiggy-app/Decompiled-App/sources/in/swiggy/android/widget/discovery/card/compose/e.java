package in.swiggy.android.widget.discovery.card.compose;

import android.content.Context;
import android.view.TextureView;
import androidx.compose.runtime.d0;
import com.google.android.exoplayer2.r;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70334a;
    public final /* synthetic */ r b;

    public /* synthetic */ e(r rVar, int i2) {
        this.f70334a = i2;
        this.b = rVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f70334a;
        r rVar = this.b;
        switch (i2) {
            case 0:
                TextureView textureView = (TextureView) obj;
                textureView.getClass();
                rVar.E(textureView);
                return Unit.f87273a;
            case 1:
                ((d0) obj).getClass();
                return new in.swiggy.android.widget.entity.masthead.compose.n(rVar, 0);
            case 2:
                Context context = (Context) obj;
                context.getClass();
                StyledPlayerView styledPlayerView = new StyledPlayerView(context);
                styledPlayerView.setPlayer(rVar);
                styledPlayerView.setUseController(false);
                styledPlayerView.setShowVrButton(false);
                styledPlayerView.setShowNextButton(false);
                styledPlayerView.setShowPreviousButton(false);
                styledPlayerView.setResizeMode(4);
                return styledPlayerView;
            case 3:
                StyledPlayerView styledPlayerView2 = (StyledPlayerView) obj;
                styledPlayerView2.getClass();
                styledPlayerView2.setPlayer(rVar);
                return Unit.f87273a;
            case 4:
                ((d0) obj).getClass();
                return new in.swiggy.android.widget.entity.masthead.compose.n(rVar, 1);
            default:
                Context context2 = (Context) obj;
                context2.getClass();
                StyledPlayerView styledPlayerView3 = new StyledPlayerView(context2);
                styledPlayerView3.setPlayer(rVar);
                styledPlayerView3.setUseController(false);
                styledPlayerView3.setShowVrButton(false);
                styledPlayerView3.setShowNextButton(false);
                styledPlayerView3.setShowPreviousButton(false);
                styledPlayerView3.setResizeMode(4);
                return styledPlayerView3;
        }
    }
}
