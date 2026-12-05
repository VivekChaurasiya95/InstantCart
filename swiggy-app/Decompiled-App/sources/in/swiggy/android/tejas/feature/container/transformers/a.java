package in.swiggy.android.tejas.feature.container.transformers;

import com.swiggy.gandalf.widgets.v2.Container;
import com.swiggy.gandalf.widgets.v2.ImageTooltipInfo;
import in.swiggy.android.tejas.commons.container.model.ContainerBackground;
import in.swiggy.android.tejas.commons.container.model.ImageToolTip;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Container.Background background = (Container.Background) obj;
        background.getClass();
        ImageTooltipInfo image_tooltip = background.getImage_tooltip();
        ImageToolTip imageToolTip = null;
        String image = image_tooltip != null ? image_tooltip.getImage() : null;
        if (image == null) {
            image = "";
        }
        if (image.length() > 0) {
            ImageTooltipInfo image_tooltip2 = background.getImage_tooltip();
            String image2 = image_tooltip2 != null ? image_tooltip2.getImage() : null;
            String str = image2 != null ? image2 : "";
            ImageTooltipInfo image_tooltip3 = background.getImage_tooltip();
            int width = image_tooltip3 != null ? image_tooltip3.getWidth() : 0;
            ImageTooltipInfo image_tooltip4 = background.getImage_tooltip();
            imageToolTip = new ImageToolTip(str, width, image_tooltip4 != null ? image_tooltip4.getHeight() : 0);
        }
        return new ContainerBackground(background.getLotte_url(), background.getImage(), background.getFrequency_capping(), imageToolTip);
    }
}
