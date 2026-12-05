package in.swiggy.android.widget.instamart.item.component.reels;

import android.content.Context;
import android.util.AttributeSet;
import android.view.TextureView;
import com.google.android.exoplayer2.r;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class ImReelsPlayerView extends TextureView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f74012a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImReelsPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        setOpaque(true);
    }

    public final r getPlayer() {
        return this.f74012a;
    }

    public final void setPlayer(r rVar) {
        r rVar2 = this.f74012a;
        if (rVar2 == rVar) {
            return;
        }
        if (rVar2 != null) {
            rVar2.M(this);
        }
        this.f74012a = rVar;
        if (rVar != null) {
            rVar.E(this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ImReelsPlayerView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ ImReelsPlayerView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
