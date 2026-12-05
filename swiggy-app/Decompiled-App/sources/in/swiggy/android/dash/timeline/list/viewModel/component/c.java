package in.swiggy.android.dash.timeline.list.viewModel.component;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import in.swiggy.android.dash.timeline.list.viewModel.z;
import in.swiggy.android.tejas.feature.timeline.model.CartInfo;
import in.swiggy.android.tejas.feature.timeline.model.Image;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends z {
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableArrayList f41008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f41009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f41010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f41011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f41012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f41013h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f41014i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f41015j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f41016k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(TimelineState timelineState, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar) {
        super("image_collection_view");
        timelineState.getClass();
        this.b = cVar;
        this.f41008c = new ObservableArrayList();
        this.f41009d = new ObservableField("");
        this.f41010e = new ObservableField(8);
        this.f41011f = new ObservableField(8);
        this.f41012g = kVar.n(in.swiggy.android.dash.f.dimen_284dp);
        this.f41013h = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_300dp);
        this.f41014i = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_213dp);
        this.f41015j = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d() - kVar.n(in.swiggy.android.dash.f.dimen_53dp);
        this.f41016k = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
        e(timelineState);
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final boolean d() {
        Integer num = (Integer) this.f41010e.b;
        if (num != null && num.intValue() == 0) {
            return true;
        }
        Integer num2 = (Integer) this.f41011f.b;
        return num2 != null && num2.intValue() == 0;
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final void e(TimelineState timelineState) {
        CartInfo cartInfo;
        List<Image> images;
        CartInfo cartInfo2;
        List<Image> images2;
        CartInfo cartInfo3;
        List images3;
        int size = 0;
        timelineState.getClass();
        ObservableArrayList observableArrayList = this.f41008c;
        observableArrayList.clear();
        MetaInfo meta = timelineState.getMeta();
        if (meta != null && (cartInfo3 = meta.getCartInfo()) != null && (images3 = cartInfo3.getImages()) != null) {
            size = images3.size();
        }
        ObservableField observableField = this.f41010e;
        ObservableField observableField2 = this.f41011f;
        if (size == 1) {
            observableField.f(8);
            observableField2.f(0);
            MetaInfo meta2 = timelineState.getMeta();
            if (meta2 == null || (cartInfo2 = meta2.getCartInfo()) == null || (images2 = cartInfo2.getImages()) == null) {
                return;
            }
            for (Image image : images2) {
                this.f41009d.f(in.swiggy.android.commons.utils.contextservice.c.l(this.b, this.f41013h, this.f41015j, image != null ? image.getId() : null, null, 56));
            }
            return;
        }
        if (size <= 1) {
            observableField.f(8);
            observableField2.f(8);
            return;
        }
        observableField.f(0);
        observableField2.f(8);
        MetaInfo meta3 = timelineState.getMeta();
        if (meta3 == null || (cartInfo = meta3.getCartInfo()) == null || (images = cartInfo.getImages()) == null) {
            return;
        }
        for (Image image2 : images) {
            String strL = in.swiggy.android.commons.utils.contextservice.c.l(this.b, this.f41012g, this.f41014i, image2 != null ? image2.getId() : null, null, 56);
            int i2 = this.f41016k;
            observableArrayList.add(new b(strL, i2, i2));
        }
    }
}
