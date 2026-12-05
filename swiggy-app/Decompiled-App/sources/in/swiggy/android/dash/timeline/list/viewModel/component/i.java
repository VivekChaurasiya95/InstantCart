package in.swiggy.android.dash.timeline.list.viewModel.component;

import androidx.databinding.ObservableField;
import in.swiggy.android.dash.timeline.list.viewModel.z;
import in.swiggy.android.tejas.feature.timeline.model.InstructionData;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.TextDetailInfo;
import in.swiggy.android.tejas.feature.timeline.model.TextSpan;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends z {
    public final /* synthetic */ in.swiggy.android.commonapp.navigator.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f41051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.fonts.d f41052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f41053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dash.analytics.a f41054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dash.timeline.k f41055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f41056h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f41057i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Function0 f41058j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(TimelineState timelineState, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.dash.analytics.a aVar2, in.swiggy.android.dash.timeline.k kVar2) {
        super("item_detail_view");
        timelineState.getClass();
        aVar2.getClass();
        this.b = new in.swiggy.android.commonapp.navigator.d(4);
        this.f41051c = aVar;
        this.f41052d = dVar;
        this.f41053e = kVar;
        this.f41054f = aVar2;
        this.f41055g = kVar2;
        this.f41056h = new ObservableField();
        this.f41057i = new ObservableField();
        this.f41058j = new in.swiggy.android.dash.timeline.list.viewModel.f(11);
        e(timelineState);
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final void b() {
        in.swiggy.android.dash.analytics.a aVar = this.f41054f;
        c(this.f41051c, aVar.b, "impression-see-all-items", aVar.f40760a, aVar.f40761c);
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final boolean d() {
        CharSequence charSequence = (CharSequence) this.f41056h.b;
        return !(charSequence == null || StringsKt.T(charSequence));
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final void e(TimelineState timelineState) {
        String string;
        TextDetailInfo textDetailInfo;
        TextSpan viewAction;
        TextDetailInfo textDetailInfo2;
        InstructionData viewText;
        List spans;
        timelineState.getClass();
        MetaInfo meta = timelineState.getMeta();
        this.f41056h.f((meta == null || (textDetailInfo2 = meta.getTextDetailInfo()) == null || (viewText = textDetailInfo2.getViewText()) == null || (spans = viewText.getSpans()) == null) ? null : com.payu.crashlogger.e.y(spans, -16777216, this.f41052d));
        MetaInfo meta2 = timelineState.getMeta();
        if (meta2 == null || (textDetailInfo = meta2.getTextDetailInfo()) == null || (viewAction = textDetailInfo.getViewAction()) == null || (string = viewAction.getText()) == null) {
            string = this.f41053e.getString(in.swiggy.android.dash.l.see_all_items);
        }
        this.f41057i.f(string);
        this.f41058j = new in.swiggy.android.composer.feature.referral.ui.n(28, this, timelineState);
    }
}
