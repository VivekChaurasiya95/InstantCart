package in.swiggy.android.dash.timeline.list.viewModel.component;

import androidx.databinding.ObservableField;
import in.swiggy.android.dash.timeline.list.viewModel.z;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.TextLabelInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.List;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class t extends z {
    public final in.swiggy.android.commonsui.view.fonts.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f41109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f41110d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(TimelineState timelineState, in.swiggy.android.commonsui.view.fonts.d dVar) {
        super("text_label");
        timelineState.getClass();
        this.b = dVar;
        this.f41109c = new ObservableField();
        this.f41110d = new ObservableField();
        e(timelineState);
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final boolean d() {
        CharSequence charSequence = (CharSequence) this.f41109c.b;
        return !(charSequence == null || StringsKt.T(charSequence));
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final void e(TimelineState timelineState) {
        TextLabelInfo textLabelInfo;
        TextLabelInfo textLabelInfo2;
        List spans;
        timelineState.getClass();
        MetaInfo meta = timelineState.getMeta();
        String bgColor = null;
        this.f41109c.f((meta == null || (textLabelInfo2 = meta.getTextLabelInfo()) == null || (spans = textLabelInfo2.getSpans()) == null) ? null : com.payu.crashlogger.e.y(spans, -16777216, this.b));
        MetaInfo meta2 = timelineState.getMeta();
        if (meta2 != null && (textLabelInfo = meta2.getTextLabelInfo()) != null) {
            bgColor = textLabelInfo.getBgColor();
        }
        this.f41110d.f(Integer.valueOf(in.swiggy.android.instamart_widgets.di.b.V(bgColor, 0)));
    }
}
