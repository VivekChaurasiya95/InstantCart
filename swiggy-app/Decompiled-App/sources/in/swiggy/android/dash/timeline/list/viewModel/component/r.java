package in.swiggy.android.dash.timeline.list.viewModel.component;

import androidx.databinding.ObservableField;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dash.timeline.list.viewModel.z;
import in.swiggy.android.tejas.feature.timeline.model.Image;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.TextGifInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class r extends z {
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.fonts.d f41102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f41103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f41104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f41105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f41106g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(TimelineState timelineState, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commonsui.view.fonts.d dVar) {
        super("text_gif");
        timelineState.getClass();
        this.b = cVar;
        this.f41102c = dVar;
        this.f41103d = new ObservableField();
        this.f41104e = new ObservableField();
        this.f41105f = new ObservableField();
        this.f41106g = new ObservableField(8);
        e(timelineState);
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final boolean d() {
        CharSequence charSequence = (CharSequence) this.f41103d.b;
        return !(charSequence == null || StringsKt.T(charSequence));
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final void e(TimelineState timelineState) {
        TextGifInfo textGifInfo;
        Image image;
        String id;
        TextGifInfo textGifInfo2;
        TextGifInfo textGifInfo3;
        List spans;
        timelineState.getClass();
        HashMap mapE = p0.e(new Pair("id", timelineState.getId()));
        MetaInfo meta = timelineState.getMeta();
        String strF = null;
        this.f41103d.f((meta == null || (textGifInfo3 = meta.getTextGifInfo()) == null || (spans = textGifInfo3.getSpans()) == null) ? null : com.payu.crashlogger.e.y(spans, -16777216, this.f41102c));
        MetaInfo meta2 = timelineState.getMeta();
        this.f41104e.f(Integer.valueOf(in.swiggy.android.instamart_widgets.di.b.V((meta2 == null || (textGifInfo2 = meta2.getTextGifInfo()) == null) ? null : textGifInfo2.getBgColor(), 0)));
        MetaInfo meta3 = timelineState.getMeta();
        if (meta3 != null && (textGifInfo = meta3.getTextGifInfo()) != null && (image = textGifInfo.getImage()) != null && (id = image.getId()) != null) {
            Boolean boolValueOf = Boolean.valueOf(StringsKt.K(id, "https://", false));
            Boolean bool = Boolean.TRUE;
            strF = (boolValueOf.equals(bool) || Boolean.valueOf(StringsKt.K(id, "http://", false)).equals(bool)) ? id : in.swiggy.android.commons.utils.contextservice.c.f(this.b, -1, -1, id, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        }
        ObservableField observableField = this.f41105f;
        observableField.f(strF);
        String str = (String) observableField.b;
        this.f41106g.f(Integer.valueOf(com.facebook.appevents.j.C(Boolean.valueOf(str == null || str.length() == 0)) ? 0 : 8));
    }
}
