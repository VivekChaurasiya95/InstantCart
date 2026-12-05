package in.swiggy.android.feature.offers.newsortfilter.viewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Facet f49638a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f49639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableBoolean f49640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f49641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f49642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f49643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f49644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f49645i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f49646j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f49647k;

    public d(Facet facet, String str, boolean z, int i2, Function1 function1) {
        facet.getClass();
        str.getClass();
        this.f49638a = facet;
        this.b = i2;
        this.f49639c = function1;
        this.f49640d = new ObservableBoolean(z);
        ObservableField observableField = new ObservableField();
        this.f49641e = observableField;
        ObservableField observableField2 = new ObservableField();
        this.f49642f = observableField2;
        this.f49643g = new ObservableField(TextStyle.BODY1_MEDIUM);
        this.f49644h = new ObservableField(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        ObservableField observableField3 = new ObservableField("Unselected");
        this.f49645i = observableField3;
        this.f49646j = new ObservableField("Select");
        ObservableField observableField4 = new ObservableField("");
        this.f49647k = observableField4;
        a(z);
        observableField4.f(facet.getTitle() + " " + observableField3.b);
        in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
        if (str.equals(in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RADIO)) {
            observableField.f(0);
            observableField2.f(4);
        } else {
            observableField.f(4);
            observableField2.f(0);
        }
    }

    public final void a(boolean z) {
        ObservableField observableField = this.f49646j;
        Facet facet = this.f49638a;
        ObservableField observableField2 = this.f49647k;
        ObservableField observableField3 = this.f49644h;
        ObservableField observableField4 = this.f49643g;
        ObservableField observableField5 = this.f49645i;
        if (z) {
            observableField4.f(TextStyle.SUBHEADER1_BOLD);
            observableField3.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
            observableField5.f("Selected");
            observableField2.f(facet.getTitle() + " " + observableField5.b);
            observableField.f("UnSelect");
        } else {
            observableField3.f(TextColor.TEXT_COLOR_MED_EMPHASIS);
            observableField4.f(TextStyle.SUBHEADER1_REGULAR);
            observableField5.f("UnSelected");
            observableField2.f(facet.getTitle() + " " + observableField5.b);
            observableField.f("Select");
        }
        this.f49640d.f(z);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
