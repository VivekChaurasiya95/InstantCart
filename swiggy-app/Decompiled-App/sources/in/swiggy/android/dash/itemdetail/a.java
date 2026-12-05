package in.swiggy.android.dash.itemdetail;

import android.text.SpannableString;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.facebook.appevents.internal.e;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.view.fonts.d;
import in.swiggy.android.dash.g;
import in.swiggy.android.dash.l;
import in.swiggy.android.dash.timeline.list.model.ItemDetailRowModel;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.feature.timeline.model.ItemInfo;
import in.swiggy.android.tejas.feature.timeline.model.PaymentDetailUnit;
import in.swiggy.android.tejas.feature.timeline.model.TextSpan;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.a0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ItemInfo f40812a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f40813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f40814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f40815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f40816f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableArrayList f40817g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f40818h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f40819i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableInt f40820j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f40821k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f40822l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f40823m;

    /* JADX WARN: Code duplicated, block: B:72:0x0186  */
    public a(ArrayList arrayList, ItemInfo itemInfo, d dVar, k kVar) {
        boolean z;
        String str;
        PaymentDetailUnit bottomLineItem;
        PaymentDetailUnit bottomLineItem2;
        CharSequence charSequence;
        TextSpan amount;
        TextSpan text;
        dVar.getClass();
        kVar.getClass();
        this.f40812a = itemInfo;
        this.b = dVar;
        this.f40813c = kVar;
        this.f40814d = new ObservableField();
        this.f40815e = new ObservableField();
        this.f40816f = new ObservableInt(8);
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.f40817g = observableArrayList;
        this.f40818h = new ObservableField();
        this.f40819i = new ObservableField();
        this.f40820j = new ObservableInt(8);
        ObservableField observableField = new ObservableField();
        this.f40821k = observableField;
        ObservableField observableField2 = new ObservableField();
        this.f40822l = observableField2;
        this.f40823m = new ObservableInt();
        String headerTitle = (itemInfo == null || (headerTitle = itemInfo.getHeaderTitle()) == null) ? "" : headerTitle;
        observableField.f(StringsKt.T(headerTitle) ? kVar.getString(l.all_item) : headerTitle);
        observableField2.f(Integer.valueOf(e.Q(itemInfo != null ? itemInfo.getHeaderBgColor() : null, kVar.a(f.candy_blue08))));
        observableArrayList.clear();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ItemDetailRowModel itemDetailRowModel = (ItemDetailRowModel) it.next();
                this.f40817g.add(new in.swiggy.android.dash.itemdetail.list.a(itemDetailRowModel.f40974a, itemDetailRowModel.f40975c, this.f40813c, itemDetailRowModel.f40976d, this.b));
            }
        }
        this.f40823m.f(g.white_bg_with_top_radius);
        ObservableField observableField3 = this.f40815e;
        d dVar2 = this.b;
        k kVar2 = this.f40813c;
        ObservableField observableField4 = this.f40814d;
        ItemInfo itemInfo2 = this.f40812a;
        PaymentDetailUnit topLineItem = itemInfo2 != null ? itemInfo2.getTopLineItem() : null;
        observableField4.f((topLineItem == null || (text = topLineItem.getText()) == null) ? null : com.payu.crashlogger.e.x(text, kVar2.a(f.blackGrape90), dVar2));
        observableField3.f((topLineItem == null || (amount = topLineItem.getAmount()) == null) ? null : com.payu.crashlogger.e.x(amount, kVar2.a(f.blackGrape90), dVar2));
        ObservableInt observableInt = this.f40816f;
        CharSequence charSequence2 = (CharSequence) observableField4.b;
        observableInt.f((charSequence2 == null || charSequence2.length() == 0 || (charSequence = (CharSequence) observableField3.b) == null || charSequence.length() == 0) ? 8 : 0);
        ObservableField observableField5 = this.f40819i;
        ObservableField observableField6 = this.f40818h;
        ItemInfo itemInfo3 = this.f40812a;
        observableField6.f(com.payu.crashlogger.e.y(a0.j((itemInfo3 == null || (bottomLineItem2 = itemInfo3.getBottomLineItem()) == null) ? null : bottomLineItem2.getText(), new TextSpan(46), (itemInfo3 == null || (bottomLineItem = itemInfo3.getBottomLineItem()) == null) ? null : bottomLineItem.getAmount()), this.f40813c.a(f.black100), this.b));
        observableField5.f(itemInfo3 != null ? itemInfo3.getRefundText() : null);
        SpannableString spannableString = (SpannableString) observableField6.b;
        if (spannableString != null) {
            z = (StringsKt.T(spannableString) ^ true) && (str = (String) observableField5.b) != null && (StringsKt.T(str) ^ true);
        }
        this.f40820j.f(z ? 0 : 8);
    }
}
