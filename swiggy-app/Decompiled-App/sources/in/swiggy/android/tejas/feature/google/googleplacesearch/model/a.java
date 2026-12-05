package in.swiggy.android.tejas.feature.google.googleplacesearch.model;

import com.bumptech.glide.d;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0006R\u0018\u0010$\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u0006R\u0018\u0010%\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0006¨\u0006&"}, d2 = {"Lin/swiggy/android/tejas/feature/google/googleplacesearch/model/a;", "", "<init>", "()V", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Ljava/lang/String;", "a", "()Ljava/lang/String;", "k", "(Ljava/lang/String;)V", "id", "b", "setId", "placeId", "c", "l", "", "Lin/swiggy/android/tejas/feature/google/googleplacesearch/model/b;", "terms", "Ljava/util/List;", "f", "()Ljava/util/List;", "setTerms", "(Ljava/util/List;)V", "types", "g", "m", "Lin/swiggy/android/tejas/feature/google/googleplacesearch/model/c;", "structuredFormatting", "Lin/swiggy/android/tejas/feature/google/googleplacesearch/model/c;", "getStructuredFormatting", "()Lin/swiggy/android/tejas/feature/google/googleplacesearch/model/c;", "setStructuredFormatting", "(Lin/swiggy/android/tejas/feature/google/googleplacesearch/model/c;)V", "areaName", "cityAndState", EntityTileTextContainer.AREA, "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class a {
    private String area;
    private String areaName;
    private String cityAndState;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private String description;

    @SerializedName("id")
    private String id;

    @SerializedName("place_id")
    private String placeId;

    @SerializedName("structured_formatting")
    private c structuredFormatting;

    @SerializedName("terms")
    private List<b> terms = new ArrayList();

    @SerializedName("types")
    private List<String> types = new ArrayList();

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    public final String d() {
        String secondaryText;
        List<b> list = this.terms;
        if (list != null && !list.isEmpty() && list.size() > 2) {
            int size = list.size() - 1;
            ArrayList arrayList = new ArrayList();
            Iterator it = new ArrayList(list.subList(1, size)).iterator();
            it.getClass();
            while (it.hasNext()) {
                String value = ((b) it.next()).getValue();
                if (value != null) {
                    arrayList.add(value);
                }
            }
            return d.j0(arrayList);
        }
        c cVar = this.structuredFormatting;
        if (Intrinsics.e((cVar == null || (secondaryText = cVar.getSecondaryText()) == null) ? null : Boolean.valueOf(com.google.android.play.core.appupdate.b.v0(secondaryText)), Boolean.TRUE)) {
            c cVar2 = this.structuredFormatting;
            if (cVar2 != null) {
                return cVar2.getSecondaryText();
            }
            return null;
        }
        String str = this.cityAndState;
        if (str != null) {
            return str;
        }
        List<b> list2 = this.terms;
        List<b> list3 = list2;
        if (list3 == null || list3.isEmpty() || list2.size() <= 3) {
            return "";
        }
        int size2 = list2.size() - 3;
        int size3 = list2.size() - 1;
        ArrayList arrayList2 = new ArrayList();
        if (size2 < size3) {
            Iterator it2 = new ArrayList(list2.subList(size2, size3)).iterator();
            it2.getClass();
            while (it2.hasNext()) {
                String value2 = ((b) it2.next()).getValue();
                if (value2 != null) {
                    arrayList2.add(value2);
                }
            }
        } else {
            String value3 = list2.get(size2).getValue();
            if (value3 != null) {
                arrayList2.add(value3);
            }
        }
        return d.j0(arrayList2);
    }

    public final String e() {
        String mainText;
        c cVar = this.structuredFormatting;
        if (Intrinsics.e((cVar == null || (mainText = cVar.getMainText()) == null) ? null : Boolean.valueOf(com.google.android.play.core.appupdate.b.v0(mainText)), Boolean.TRUE)) {
            c cVar2 = this.structuredFormatting;
            if (cVar2 != null) {
                return cVar2.getMainText();
            }
            return null;
        }
        String str = this.areaName;
        if (str != null) {
            return str;
        }
        List<b> list = this.terms;
        if (list == null || list.isEmpty() || list.size() <= 2) {
            return this.description;
        }
        ArrayList arrayList = new ArrayList();
        List<b> list2 = this.terms;
        List<b> listSubList = list2 != null ? list2.subList(0, 2) : null;
        if (listSubList != null) {
            Iterator<T> it = listSubList.iterator();
            while (it.hasNext()) {
                String value = ((b) it.next()).getValue();
                if (value != null) {
                    arrayList.add(value);
                }
            }
        }
        return d.j0(arrayList);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getTerms() {
        return this.terms;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final List getTypes() {
        return this.types;
    }

    public final void h(String str) {
        this.area = str;
    }

    public final void i(String str) {
        this.areaName = str;
    }

    public final void j(String str) {
        this.cityAndState = str;
    }

    public final void k(String str) {
        this.description = str;
    }

    public final void l(String str) {
        this.placeId = str;
    }

    public final void m(List list) {
        this.types = list;
    }

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
