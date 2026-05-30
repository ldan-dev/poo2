/*
 * Decompiled with CFR 0.152.
 */
package com.graphbuilder.math.func;

import com.graphbuilder.math.func.Function;

public class MinFunction
implements Function {
    @Override
    public double of(double[] d, int numParam) {
        if (numParam == 0) {
            return Double.MIN_VALUE;
        }
        double min = Double.MAX_VALUE;
        for (int i = 0; i < numParam; ++i) {
            if (!(d[i] < min)) continue;
            min = d[i];
        }
        return min;
    }

    @Override
    public boolean acceptNumParam(int numParam) {
        return numParam >= 0;
    }

    public String toString() {
        return "min(x1, x2, ..., xn)";
    }
}

