package in.swiggy.android.dash.timeline.list.viewModel.component;

import android.text.SpannableString;
import androidx.databinding.ObservableField;
import in.swiggy.android.dash.timeline.list.viewModel.z;
import in.swiggy.android.tejas.feature.timeline.model.DeInfo;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.TextLabelInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class q extends z {
    public final in.swiggy.android.commonsui.view.fonts.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f41096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsFeature.utils.a f41097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f41098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f41099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Function0 f41100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f41101h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(TimelineState timelineState, in.swiggy.android.commonsui.view.fonts.d dVar, Function1 function1, in.swiggy.android.commonsFeature.utils.a aVar) {
        super("text_de_call");
        timelineState.getClass();
        function1.getClass();
        this.b = dVar;
        this.f41096c = function1;
        this.f41097d = aVar;
        this.f41098e = new ObservableField();
        this.f41099f = new ObservableField(8);
        this.f41100g = new in.swiggy.android.dash.timeline.list.viewModel.f(15);
        this.f41101h = new ObservableField();
        e(timelineState);
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final boolean d() {
        Integer num;
        SpannableString spannableString = (SpannableString) this.f41098e.b;
        return spannableString != null && (StringsKt.T(spannableString) ^ true) && (num = (Integer) this.f41099f.b) != null && num.intValue() == 0;
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final void e(TimelineState timelineState) {
        TextLabelInfo textLabelInfo;
        List spans;
        timelineState.getClass();
        MetaInfo meta = timelineState.getMeta();
        this.f41098e.f((meta == null || (textLabelInfo = meta.getTextLabelInfo()) == null || (spans = textLabelInfo.getSpans()) == null) ? null : com.payu.crashlogger.e.y(spans, -16777216, this.b));
        DeInfo deInfo = timelineState.getDeInfo();
        String mobile = deInfo != null ? deInfo.getMobile() : null;
        ObservableField observableField = this.f41099f;
        if (mobile == null) {
            DeInfo deInfo2 = timelineState.getDeInfo();
            if ((deInfo2 != null ? deInfo2.getAltMobile() : null) == null) {
                observableField.f(8);
                return;
            }
        }
        DeInfo deInfo3 = timelineState.getDeInfo();
        String image = deInfo3 != null ? deInfo3.getImage() : null;
        if (image != null && !StringsKt.T(image)) {
            String strA = this.f41097d.a(image);
            if (!StringsKt.T(strA)) {
                ObservableField observableField2 = this.f41101h;
                if (!Intrinsics.e(observableField2.b, strA)) {
                    observableField2.f(strA);
                }
            }
        }
        this.f41100g = new in.swiggy.android.composer.feature.referral.ui.n(29, this, timelineState);
        observableField.f(0);
    }
}
