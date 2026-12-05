package in.swiggy.android.dash.tracking.header;

import android.text.SpannableString;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.facebook.appevents.internal.e;
import in.swiggy.android.commonsui.view.fonts.d;
import in.swiggy.android.tejas.feature.timeline.model.Image;
import in.swiggy.android.tejas.feature.timeline.model.TimelineResponseData;
import in.swiggy.android.tejas.feature.timeline.model.header.HeaderInfo;
import in.swiggy.android.tejas.feature.timeline.model.header.HeaderInstruction;
import in.swiggy.android.tejas.feature.timeline.model.header.TrackingHeaderInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f41284a;
    public final ObservableField b = new ObservableField();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f41285c = new ObservableField(8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f41286d = new ObservableField(8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f41287e = new ObservableField();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f41288f = new ObservableInt();

    public b(TimelineResponseData timelineResponseData, d dVar) {
        this.f41284a = dVar;
        a(timelineResponseData);
    }

    public final void a(TimelineResponseData timelineResponseData) {
        String id;
        List spans;
        HeaderInfo headerInfo;
        TrackingHeaderInfo trackingHeader = (timelineResponseData == null || (headerInfo = timelineResponseData.getHeaderInfo()) == null) ? null : headerInfo.getTrackingHeader();
        ObservableField observableField = this.f41285c;
        if (trackingHeader == null) {
            observableField.f(8);
            return;
        }
        HeaderInstruction instruction = trackingHeader.getInstruction();
        String bgColor = instruction != null ? instruction.getBgColor() : null;
        this.f41288f.f(bgColor != null ? e.Q(bgColor, -1) : -1);
        HeaderInstruction instruction2 = trackingHeader.getInstruction();
        SpannableString spannableStringY = (instruction2 == null || (spans = instruction2.getSpans()) == null) ? null : com.payu.crashlogger.e.y(spans, -16777216, this.f41284a);
        ObservableField observableField2 = this.b;
        observableField2.f(spannableStringY);
        HeaderInstruction instruction3 = trackingHeader.getInstruction();
        Image image = instruction3 != null ? instruction3.getImage() : null;
        ObservableField observableField3 = this.f41286d;
        if (image == null || (id = image.getId()) == null || StringsKt.T(id)) {
            observableField3.f(8);
        } else {
            observableField3.f(0);
            this.f41287e.f(image.getId());
        }
        SpannableString spannableString = (SpannableString) observableField2.b;
        observableField.f(Integer.valueOf(Intrinsics.e(spannableString != null ? Boolean.valueOf(StringsKt.T(spannableString) ^ true) : null, Boolean.TRUE) ? 0 : 8));
    }
}
