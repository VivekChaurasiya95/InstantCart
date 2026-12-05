package in.swiggy.dls.componentkit.ratingbar;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public enum SimpleRatingBar$Gravity {
    Left(0),
    Right(1);

    int id;

    SimpleRatingBar$Gravity(int i2) {
        this.id = i2;
    }

    public static SimpleRatingBar$Gravity fromId(int i2) {
        for (SimpleRatingBar$Gravity simpleRatingBar$Gravity : values()) {
            if (simpleRatingBar$Gravity.id == i2) {
                return simpleRatingBar$Gravity;
            }
        }
        LogInstrumentation.w("SimpleRatingBar", "Gravity chosen is neither 'left' nor 'right', I will set it to Left");
        return Left;
    }
}
