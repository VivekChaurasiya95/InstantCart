package in.swiggy.android.tejas.commons.feature.listing.searchbar.model;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003Jh\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012¨\u0006/"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/searchbar/model/SearchBarItem;", "", ComposeSessionReplayConstants.CSS.PLACEHOLDER, "", "category", ComposeSessionReplayConstants.CSS.HEIGHT, "", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "renderType", "Lin/swiggy/android/tejas/commons/feature/listing/searchbar/model/RenderType;", "initialPlaceHolder", "tokens", "", "staticPlaceholder", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/feature/listing/searchbar/model/RenderType;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getPlaceholder", "()Ljava/lang/String;", "getCategory", "getHeight", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getRenderType", "()Lin/swiggy/android/tejas/commons/feature/listing/searchbar/model/RenderType;", "getInitialPlaceHolder", "getTokens", "()Ljava/util/List;", "getStaticPlaceholder", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/feature/listing/searchbar/model/RenderType;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lin/swiggy/android/tejas/commons/feature/listing/searchbar/model/SearchBarItem;", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SearchBarItem {

    @NotNull
    private final String category;
    private final CTA cta;
    private final Float height;

    @NotNull
    private final String initialPlaceHolder;

    @NotNull
    private final String placeholder;

    @NotNull
    private final RenderType renderType;

    @NotNull
    private final String staticPlaceholder;

    @NotNull
    private final List<String> tokens;

    public SearchBarItem(String str, String str2, Float f2, CTA cta, RenderType renderType, String str3, List list, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : f2, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? RenderType.SEARCH_BAR : renderType, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? EmptyList.f87280a : list, (i2 & 128) != 0 ? "" : str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchBarItem copy$default(SearchBarItem searchBarItem, String str, String str2, Float f2, CTA cta, RenderType renderType, String str3, List list, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = searchBarItem.placeholder;
        }
        if ((i2 & 2) != 0) {
            str2 = searchBarItem.category;
        }
        if ((i2 & 4) != 0) {
            f2 = searchBarItem.height;
        }
        if ((i2 & 8) != 0) {
            cta = searchBarItem.cta;
        }
        if ((i2 & 16) != 0) {
            renderType = searchBarItem.renderType;
        }
        if ((i2 & 32) != 0) {
            str3 = searchBarItem.initialPlaceHolder;
        }
        if ((i2 & 64) != 0) {
            list = searchBarItem.tokens;
        }
        if ((i2 & 128) != 0) {
            str4 = searchBarItem.staticPlaceholder;
        }
        List list2 = list;
        String str5 = str4;
        RenderType renderType2 = renderType;
        String str6 = str3;
        return searchBarItem.copy(str, str2, f2, cta, renderType2, str6, list2, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RenderType getRenderType() {
        return this.renderType;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getInitialPlaceHolder() {
        return this.initialPlaceHolder;
    }

    @NotNull
    public final List<String> component7() {
        return this.tokens;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getStaticPlaceholder() {
        return this.staticPlaceholder;
    }

    @NotNull
    public final SearchBarItem copy(@NotNull String placeholder, @NotNull String category, Float height, CTA cta, @NotNull RenderType renderType, @NotNull String initialPlaceHolder, @NotNull List<String> tokens, @NotNull String staticPlaceholder) {
        placeholder.getClass();
        category.getClass();
        renderType.getClass();
        initialPlaceHolder.getClass();
        tokens.getClass();
        staticPlaceholder.getClass();
        return new SearchBarItem(placeholder, category, height, cta, renderType, initialPlaceHolder, tokens, staticPlaceholder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchBarItem)) {
            return false;
        }
        SearchBarItem searchBarItem = (SearchBarItem) other;
        return Intrinsics.e(this.placeholder, searchBarItem.placeholder) && Intrinsics.e(this.category, searchBarItem.category) && Intrinsics.e(this.height, searchBarItem.height) && Intrinsics.e(this.cta, searchBarItem.cta) && this.renderType == searchBarItem.renderType && Intrinsics.e(this.initialPlaceHolder, searchBarItem.initialPlaceHolder) && Intrinsics.e(this.tokens, searchBarItem.tokens) && Intrinsics.e(this.staticPlaceholder, searchBarItem.staticPlaceholder);
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final Float getHeight() {
        return this.height;
    }

    @NotNull
    public final String getInitialPlaceHolder() {
        return this.initialPlaceHolder;
    }

    @NotNull
    public final String getPlaceholder() {
        return this.placeholder;
    }

    @NotNull
    public final RenderType getRenderType() {
        return this.renderType;
    }

    @NotNull
    public final String getStaticPlaceholder() {
        return this.staticPlaceholder;
    }

    @NotNull
    public final List<String> getTokens() {
        return this.tokens;
    }

    public int hashCode() {
        int iB = w.b(this.placeholder.hashCode() * 31, 31, this.category);
        Float f2 = this.height;
        int iHashCode = (iB + (f2 == null ? 0 : f2.hashCode())) * 31;
        CTA cta = this.cta;
        return this.staticPlaceholder.hashCode() + l.d(w.b((this.renderType.hashCode() + ((iHashCode + (cta != null ? cta.hashCode() : 0)) * 31)) * 31, 31, this.initialPlaceHolder), 31, this.tokens);
    }

    @NotNull
    public String toString() {
        String str = this.placeholder;
        String str2 = this.category;
        Float f2 = this.height;
        CTA cta = this.cta;
        RenderType renderType = this.renderType;
        String str3 = this.initialPlaceHolder;
        List<String> list = this.tokens;
        String str4 = this.staticPlaceholder;
        StringBuilder sbW = w.w("SearchBarItem(placeholder=", str, ", category=", str2, ", height=");
        sbW.append(f2);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", renderType=");
        sbW.append(renderType);
        sbW.append(", initialPlaceHolder=");
        sbW.append(str3);
        sbW.append(", tokens=");
        sbW.append(list);
        sbW.append(", staticPlaceholder=");
        sbW.append(str4);
        sbW.append(")");
        return sbW.toString();
    }

    public SearchBarItem(@NotNull String str, @NotNull String str2, Float f2, CTA cta, @NotNull RenderType renderType, @NotNull String str3, @NotNull List<String> list, @NotNull String str4) {
        str.getClass();
        str2.getClass();
        renderType.getClass();
        str3.getClass();
        list.getClass();
        str4.getClass();
        this.placeholder = str;
        this.category = str2;
        this.height = f2;
        this.cta = cta;
        this.renderType = renderType;
        this.initialPlaceHolder = str3;
        this.tokens = list;
        this.staticPlaceholder = str4;
    }
}
