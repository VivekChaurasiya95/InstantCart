package in.swiggy.android.tejas.commons.feature.dineout.gallery.model;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.MediaCardData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/gallery/model/Gallery;", "", EntityTileTextContainer.TITLE, "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "mediaFiles", "", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/MediaCardData;", CollectionLinkProcessor.THEME, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getMediaFiles", "()Ljava/util/List;", "getTheme", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Gallery {

    @NotNull
    private final String description;

    @NotNull
    private final List<MediaCardData> mediaFiles;

    @NotNull
    private final String theme;

    @NotNull
    private final String title;

    public Gallery(@NotNull String str, @NotNull String str2, @NotNull List<MediaCardData> list, @NotNull String str3) {
        str.getClass();
        str2.getClass();
        list.getClass();
        str3.getClass();
        this.title = str;
        this.description = str2;
        this.mediaFiles = list;
        this.theme = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Gallery copy$default(Gallery gallery, String str, String str2, List list, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = gallery.title;
        }
        if ((i2 & 2) != 0) {
            str2 = gallery.description;
        }
        if ((i2 & 4) != 0) {
            list = gallery.mediaFiles;
        }
        if ((i2 & 8) != 0) {
            str3 = gallery.theme;
        }
        return gallery.copy(str, str2, list, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final List<MediaCardData> component3() {
        return this.mediaFiles;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    public final Gallery copy(@NotNull String title, @NotNull String description, @NotNull List<MediaCardData> mediaFiles, @NotNull String theme) {
        title.getClass();
        description.getClass();
        mediaFiles.getClass();
        theme.getClass();
        return new Gallery(title, description, mediaFiles, theme);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Gallery)) {
            return false;
        }
        Gallery gallery = (Gallery) other;
        return Intrinsics.e(this.title, gallery.title) && Intrinsics.e(this.description, gallery.description) && Intrinsics.e(this.mediaFiles, gallery.mediaFiles) && Intrinsics.e(this.theme, gallery.theme);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final List<MediaCardData> getMediaFiles() {
        return this.mediaFiles;
    }

    @NotNull
    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.theme.hashCode() + l.d(w.b(this.title.hashCode() * 31, 31, this.description), 31, this.mediaFiles);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.description;
        List<MediaCardData> list = this.mediaFiles;
        String str3 = this.theme;
        StringBuilder sbW = w.w("Gallery(title=", str, ", description=", str2, ", mediaFiles=");
        sbW.append(list);
        sbW.append(", theme=");
        sbW.append(str3);
        sbW.append(")");
        return sbW.toString();
    }
}
