Planet "Nibiru"
{
    ParentBody     "Sun"
    Class          "Cold GasGiant"      // Changed to "Cold" for distant orbit
    Mass           0.00006             // ~20 Earth masses (0.00006 M☉), reduced for stability
    Radius         25500               // km, unchanged
    InertiaMoment  0.35                // Unchanged
    Oblateness     0.008               // Unchanged
    RotationPeriod 15                  // hours, unchanged
    Obliquity      20                  // degrees, unchanged
    EqAscendNode   125.4               // Unchanged
    AlbedoBond     0.25                // Reduced for reddish, dusty appearance
    AlbedoGeom     0.30                // Adjusted for consistency
    Brightness     1.0                 // Standard value
    Color          [0.7, 0.3, 0.2]     // Reddish-brown, unchanged

    Atmosphere
    {
        Model      "Jupiter"           // Changed to gas giant model
        Height     200                // Increased for massive planet
        Density    100                // Relative units, increased for gas giant
        Pressure   10                 // bar, typical for gas giant outer layers
        Greenhouse 80                 // Unchanged, speculative for warmth
        Bright     8                  // Unchanged
        Opacity    1.2                // Unchanged
        SkyLight   2.5                // Unchanged
        Hue        0.05               // Reddish sky, unchanged
        Saturation 0.8                // Unchanged
        Composition
        {
            H2    0.65               // Adjusted for gas giant
            He    0.25               // Unchanged
            CH4   0.08               // Reduced for realism
            CO    0.01               // Reduced for realism
            N2    0.01               // Reduced for realism
        }
    }

    Clouds
    {
        Height     50.0              // Adjusted for gas giant bands
        Velocity   150.0             // Unchanged
        Coverage   0.5               // Increased for visible cloud bands
        Hapke      0.3               // Unchanged
    }

    Rings
    {
        InnerRadius 1.8             // Unchanged, ~45,900 km
        OuterRadius 3.5             // Unchanged, ~89,250 km
        Color      [0.6, 0.4, 0.3]  // Unchanged
        Brightness 0.4              // Unchanged
        Density    0.5              // Corrected from 1e6
    }

    NoLava         true            // Unchanged
    NoAccretionDisk true           // Unchanged
    NoCometTail    true            // Unchanged

    Orbit
    {
        RefPlane       "Ecliptic"   // Unchanged
        SemiMajorAxis  235          // Adjusted for 3,600-year period
        Period         3600         // Unchanged
        Eccentricity   0.99         // Slightly reduced for stability
        Inclination    30.0         // Unchanged
        AscendingNode  178.2       // Unchanged
        ArgOfPericenter 255.1      // Unchanged
        MeanAnomaly    180         // Changed to aphelion for "far away" position
    }
