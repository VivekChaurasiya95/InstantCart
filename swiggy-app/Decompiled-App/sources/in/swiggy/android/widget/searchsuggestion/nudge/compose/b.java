package in.swiggy.android.widget.searchsuggestion.nudge.compose;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f78265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f78266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SearchSuggestionNudgeCategoryPresentation f78267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextColor f78268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f78269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f78270i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f78271j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f78272k;

    public b(String str, String str2, String str3, SearchSuggestionNudgeCategoryPresentation searchSuggestionNudgeCategoryPresentation, TextColor textColor, Integer num, String str4, Integer num2, String str5) {
        textColor.getClass();
        str4.getClass();
        str5.getClass();
        this.f78264c = str;
        this.f78265d = str2;
        this.f78266e = str3;
        this.f78267f = searchSuggestionNudgeCategoryPresentation;
        this.f78268g = textColor;
        this.f78269h = num;
        this.f78270i = str4;
        this.f78271j = num2;
        this.f78272k = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f78264c, bVar.f78264c) && Intrinsics.e(this.f78265d, bVar.f78265d) && Intrinsics.e(this.f78266e, bVar.f78266e) && this.f78267f == bVar.f78267f && this.f78268g == bVar.f78268g && Intrinsics.e(this.f78269h, bVar.f78269h) && Intrinsics.e(this.f78270i, bVar.f78270i) && Intrinsics.e(this.f78271j, bVar.f78271j) && Intrinsics.e(this.f78272k, bVar.f78272k);
    }

    public final int hashCode() {
        int iC = x0.c(this.f78268g, (this.f78267f.hashCode() + w.b(w.b(this.f78264c.hashCode() * 31, 31, this.f78265d), 31, this.f78266e)) * 31, 31);
        Integer num = this.f78269h;
        int iB = w.b((iC + (num == null ? 0 : num.hashCode())) * 31, 31, this.f78270i);
        Integer num2 = this.f78271j;
        return this.f78272k.hashCode() + ((iB + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "search_suggestion_nudge";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return l2.b;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f78264c;
    }

    public final String toString() {
        StringBuilder sbW = w.w("SearchSuggestionNudgeUiItem(id=", this.f78264c, ", title=", this.f78265d, ", category=");
        sbW.append(this.f78266e);
        sbW.append(", categoryPresentation=");
        sbW.append(this.f78267f);
        sbW.append(", categoryTextColor=");
        sbW.append(this.f78268g);
        sbW.append(", backgroundColor=");
        sbW.append(this.f78269h);
        sbW.append(", imageUrl=");
        androidx.activity.a.y(this.f78271j, this.f78270i, ", imagePlaceholderRes=", ", lottieUrl=", sbW);
        return l.v(sbW, this.f78272k, ")");
    }
}
