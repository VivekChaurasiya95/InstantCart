package in.swiggy.dls.componentkit.highlights.ui;

import android.content.Context;
import android.util.AttributeSet;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.dls.componentkit.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"Lin/swiggy/dls/componentkit/highlights/ui/HighlightsComponentV2;", "Lin/swiggy/dls/componentkit/highlights/ui/BaseHighlightsComponent;", LogCategory.CONTEXT, "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getHorizontalPadding", "", "getVerticalPadding", "setYTranslation", "", "primaryText", "Lin/swiggy/android/dls/textview/DlsTextView;", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HighlightsComponentV2 extends BaseHighlightsComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HighlightsComponentV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        context.getClass();
        setClipToPadding(false);
    }

    @Override // in.swiggy.dls.componentkit.highlights.ui.BaseHighlightsComponent
    public int getHorizontalPadding() {
        return getResources().getDimensionPixelSize(e.dls_ck_dimen_10dp);
    }

    @Override // in.swiggy.dls.componentkit.highlights.ui.BaseHighlightsComponent
    public int getVerticalPadding() {
        return getResources().getDimensionPixelSize(e.dls_ck_dimen_4dp);
    }

    @Override // in.swiggy.dls.componentkit.highlights.ui.BaseHighlightsComponent
    public void setYTranslation(@NotNull DlsTextView primaryText) {
        primaryText.getClass();
        primaryText.setTranslationY(b.DEFAULT_ASPECT_RATIO);
    }

    public /* synthetic */ HighlightsComponentV2(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
