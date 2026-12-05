package in.swiggy.address.formV2.utils;

import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import androidx.compose.ui.graphics.layer.m;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements ImageDecoder$OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28365a;

    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        switch (this.f28365a) {
            case 0:
                m.a(imageDecoder, imageInfo, source);
                break;
            default:
                in.swiggy.android.dosplitbill.utils.a.a(imageDecoder, imageInfo, source);
                break;
        }
    }
}
