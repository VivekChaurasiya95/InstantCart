package in.swiggy.android.dash.timeline.header;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.x;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.commonsui.view.fonts.d;
import in.swiggy.android.instamart_widgets.di.b;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.feature.timeline.model.TimelineResponseData;
import in.swiggy.android.tejas.feature.timeline.model.header.HeaderInfo;
import in.swiggy.android.tejas.feature.timeline.model.header.TimelineHeaderInfo;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f40965a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableBoolean f40966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f40967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f40968e;

    public a(d dVar, k kVar) {
        dVar.getClass();
        kVar.getClass();
        this.f40965a = dVar;
        this.b = kVar;
        this.f40966c = new ObservableBoolean(false);
        this.f40967d = new ObservableField();
        this.f40968e = new ObservableInt(f.white);
    }

    public final void a(TimelineResponseData timelineResponseData) {
        SpannableString spannableString;
        HeaderInfo headerInfo = timelineResponseData.getHeaderInfo();
        ObservableBoolean observableBoolean = this.f40966c;
        if (headerInfo == null) {
            observableBoolean.f(false);
            return;
        }
        observableBoolean.f(true);
        TimelineHeaderInfo timelineHeader = headerInfo.getTimelineHeader();
        if (timelineHeader != null) {
            if (timelineHeader.getText() == null) {
                spannableString = new SpannableString("");
            } else {
                String text = timelineHeader.getText();
                int length = text != null ? text.length() : 0;
                SpannableString spannableString2 = new SpannableString(l.o(timelineHeader.getText(), String.valueOf(timelineHeader.getTime())));
                spannableString2.setSpan(new ForegroundColorSpan(b.V(timelineHeader.getTextColor(), -16777216)), 0, length, 17);
                spannableString2.setSpan(new androidx.compose.ui.text.android.style.l(this.f40965a.a(Font.Bold)), length, spannableString2.length(), 17);
                String hightlightTimeColor = timelineHeader.getHightlightTimeColor();
                if (hightlightTimeColor == null || StringsKt.T(hightlightTimeColor)) {
                    spannableString2.setSpan(new ForegroundColorSpan(b.V(timelineHeader.getTimeColor(), -16777216)), length, spannableString2.length(), 17);
                } else {
                    int iV = b.V(timelineHeader.getTimeColor(), -16777216);
                    int iV2 = b.V(timelineHeader.getHightlightTimeColor(), -1);
                    int i2 = g.dimen_2dp;
                    k kVar = this.b;
                    spannableString2.setSpan(new x(iV, iV2, kVar.n(i2), kVar.n(g.dimen_4dp), kVar.n(g.dimen_4dp)), length, spannableString2.length(), 17);
                }
                spannableString = spannableString2;
            }
            this.f40967d.f(spannableString);
            this.f40968e.f(b.V(timelineHeader.getBgColor(), -1));
        }
    }
}
