{
  "format": "solidcraft/100",
  "name": "bar-end_22-20_3_holes_v3_native",
  "units": "mm",
  "params": [
    {
      "name": "tube_od",
      "expr": "22",
      "unit": "mm",
      "comment": "Carbon tube outer diameter",
      "model": false
    },
    {
      "name": "tube_id",
      "expr": "20",
      "unit": "mm",
      "comment": "Carbon tube inner diameter",
      "model": false
    },
    {
      "name": "clearance",
      "expr": "0.1",
      "unit": "mm",
      "comment": "Diametral slip-fit clearance",
      "model": false
    },
    {
      "name": "sleeve_r",
      "expr": "(tube_id - clearance) / 2",
      "unit": "mm",
      "comment": "Sleeve outer radius",
      "model": false
    },
    {
      "name": "hub_r",
      "expr": "tube_od / 2 + 0.85",
      "unit": "mm",
      "comment": "Head shoulder radius (11.85 mm, 0.85 mm shrink-tube step matching center pieces)",
      "model": false
    },
    {
      "name": "channel_dia",
      "expr": "4.2",
      "unit": "mm",
      "comment": "Leader-line channel diameter",
      "model": false
    },
    {
      "name": "channel_r",
      "expr": "sleeve_r - 1.85",
      "unit": "mm",
      "comment": "Channel radial centerline",
      "model": false
    },
    {
      "name": "bore_rear_r",
      "expr": "sleeve_r - 1.55",
      "unit": "mm",
      "comment": "Rear hollow cavity radius (1.55 mm PA12 wall)",
      "model": false
    },
    {
      "name": "bore_bolt_r",
      "expr": "sleeve_r - 3.0",
      "unit": "mm",
      "comment": "Bolt-zone hollow bore radius",
      "model": false
    },
    {
      "name": "oring_floor_r",
      "expr": "sleeve_r - 1.45",
      "unit": "mm",
      "comment": "O-ring groove floor radius (1.45 mm deep)",
      "model": false
    },
    {
      "name": "hole_d1",
      "expr": "14",
      "unit": "mm",
      "comment": "First bolt hole distance from tube end",
      "model": false
    },
    {
      "name": "hole_pitch",
      "expr": "14",
      "unit": "mm",
      "comment": "Bolt hole axial pitch",
      "model": false
    },
    {
      "name": "bolt_dia",
      "expr": "2.2",
      "unit": "mm",
      "comment": "M2 clearance bore diameter",
      "model": false
    },
    {
      "name": "csk_dia",
      "expr": "3.8",
      "unit": "mm",
      "comment": "M2 countersink diameter (90 deg)",
      "model": false
    },
    {
      "name": "hex_af",
      "expr": "3.95",
      "unit": "mm",
      "comment": "M2 hex nut pocket AF at seat",
      "model": false
    },
    {
      "name": "boss_hex_af",
      "expr": "7.0",
      "unit": "mm",
      "comment": "Bolt boss drafted hex AF at top plane Z=-2.85 (PA12 >=1.55 mm wall)",
      "model": false
    },
    {
      "name": "boss_cyl_dia",
      "expr": "5.3",
      "unit": "mm",
      "comment": "Bolt boss slim cylinder OD on bolt-entry side (PA12 >=1.55 mm wall)",
      "model": false
    },
    {
      "name": "d1",
      "expr": "4.5",
      "unit": "mm",
      "model": true
    },
    {
      "name": "d2",
      "expr": "5",
      "unit": "mm",
      "model": true
    },
    {
      "name": "d5",
      "expr": "0.32",
      "unit": "mm",
      "model": true
    },
    {
      "name": "d6",
      "expr": "0.32",
      "unit": "mm",
      "model": true
    },
    {
      "name": "d7",
      "expr": "0.32",
      "unit": "mm",
      "model": true
    },
    {
      "name": "d8",
      "expr": "0.32",
      "unit": "mm",
      "model": true
    },
    {
      "name": "d16",
      "expr": "1.40",
      "unit": "mm",
      "model": true
    },
    {
      "name": "d190",
      "expr": "3.4",
      "unit": "mm",
      "model": true
    },
    {
      "name": "d192",
      "expr": "1.7",
      "unit": "mm",
      "model": true
    },
    {
      "name": "d194",
      "expr": "3.1",
      "unit": "mm",
      "model": true
    },
    {
      "name": "d196",
      "expr": "1.5",
      "unit": "mm",
      "model": true
    },
    {
      "name": "d198",
      "expr": "1.5",
      "unit": "mm",
      "model": true
    },
    {
      "name": "d199",
      "expr": "1.52",
      "unit": "mm",
      "model": true
    }
  ],
  "features": [
    {
      "id": 1,
      "name": "LoftS0",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [0.0, 0.0, 0.0],
          "x_dir": [0.0, 1.0, 0.0],
          "y_dir": [0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [-7.0, 52.075],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [7.0, 52.075],
            "fixed": false
          },
          {
            "id": "p1",
            "pos": [7.0, 52.075],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [7.0, 25.408],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [9.256, 15.171],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [8.62505354095692, 1.9243379476000049],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [-9.027870523649426, 2.0065794124374485],
            "fixed": false
          },
          {
            "id": "p7",
            "pos": [0.0, -9.219544],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [-0.21124688810588482, -0.14632849763560096],
            "fixed": false
          },
          {
            "id": "p9",
            "pos": [-9.256, 15.171],
            "fixed": false
          },
          {
            "id": "p10",
            "pos": [-7.0, 25.408],
            "fixed": false
          },
          {
            "id": "p11",
            "pos": [-7.0, 52.075],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "s1",
            "type": "spline",
            "pts": [3, 4, 5, 6],
            "control": true,
            "degree": 3,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 9,
            "a": 7,
            "b": 6,
            "construction": false,
            "reversed": true
          },
          {
            "id": "s2",
            "type": "spline",
            "pts": [7, 10, 11, 12],
            "control": true,
            "degree": 3,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "point_on_curve",
            "p": 8,
            "c": 2
          }
        ],
        "counters": {
          "a": 1,
          "k": 3,
          "l": 1,
          "p": 11,
          "s": 2
        }
      }
    },
    {
      "id": 2,
      "name": "LoftS1",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [3.0, 0.0, 0.0],
          "x_dir": [0.0, 1.0, 0.0],
          "y_dir": [0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [-7.0, 52.075],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [7.0, 52.075],
            "fixed": false
          },
          {
            "id": "p1",
            "pos": [7.0, 52.075],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [7.0, 25.412],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [9.256, 15.171],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [8.62505354095692, 1.9243379476000049],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [-9.027870523649426, 2.0065794124374485],
            "fixed": false
          },
          {
            "id": "p7",
            "pos": [0.0, -9.219544],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [-0.21124688810588482, -0.14632849763560096],
            "fixed": false
          },
          {
            "id": "p9",
            "pos": [-9.256, 15.171],
            "fixed": false
          },
          {
            "id": "p10",
            "pos": [-7.0, 25.412],
            "fixed": false
          },
          {
            "id": "p11",
            "pos": [-7.0, 52.075],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "s1",
            "type": "spline",
            "pts": [3, 4, 5, 6],
            "control": true,
            "degree": 3,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 9,
            "a": 7,
            "b": 6,
            "construction": false,
            "reversed": true
          },
          {
            "id": "s2",
            "type": "spline",
            "pts": [7, 10, 11, 12],
            "control": true,
            "degree": 3,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "point_on_curve",
            "p": 8,
            "c": 2
          }
        ],
        "counters": {
          "a": 1,
          "k": 3,
          "l": 1,
          "p": 11,
          "s": 2
        }
      }
    },
    {
      "id": 3,
      "name": "LoftS2",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [13.478, 0.0, 0.0],
          "x_dir": [0.0, 1.0, 0.0],
          "y_dir": [0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [-8.0, 52.075],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [8.0, 52.075],
            "fixed": false
          },
          {
            "id": "p1",
            "pos": [8.0, 52.075],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [8.0, 25.408],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [9.256, 15.171],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [9.0, 2.0],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [9.0, 2.0],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [9.0, 0.0],
            "fixed": false
          },
          {
            "id": "p7",
            "pos": [8.5, -5.5],
            "fixed": false
          },
          {
            "id": "p8",
            "pos": [6.0, -7.5],
            "fixed": false
          },
          {
            "id": "p9",
            "pos": [0.0, -9.0],
            "fixed": false
          },
          {
            "id": "p10",
            "pos": [-6.0, -7.5],
            "fixed": false
          },
          {
            "id": "p11",
            "pos": [-8.5, -5.5],
            "fixed": false
          },
          {
            "id": "p12",
            "pos": [-9.0, 0.0],
            "fixed": false
          },
          {
            "id": "p13",
            "pos": [-9.0, 2.0],
            "fixed": false
          },
          {
            "id": "p14",
            "pos": [-9.0, 2.0],
            "fixed": false
          },
          {
            "id": "p15",
            "pos": [-9.256, 15.171],
            "fixed": false
          },
          {
            "id": "p16",
            "pos": [-8.0, 25.408],
            "fixed": false
          },
          {
            "id": "p17",
            "pos": [-8.0, 52.075],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "s1",
            "type": "spline",
            "pts": [3, 4, 5, 6],
            "control": true,
            "degree": 3,
            "construction": false
          },
          {
            "id": "s2",
            "type": "spline",
            "pts": [7, 8, 9, 10, 11, 12, 13, 14, 15],
            "degree": 3,
            "construction": false
          },
          {
            "id": "s3",
            "type": "spline",
            "pts": [16, 17, 18, 19],
            "control": true,
            "degree": 3,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "l": 1,
          "p": 17,
          "s": 3
        }
      }
    },
    {
      "id": 4,
      "name": "LoftS3",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [26.076, 0.0, 0.0],
          "x_dir": [0.0, 1.0, 0.0],
          "y_dir": [0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [-6.0, 52.075],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [6.0, 52.075],
            "fixed": false
          },
          {
            "id": "p1",
            "pos": [6.0, 52.075],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [6.0, 25.408],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [7.369, 14.838],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [8.49496298413803, 1.581028823456886],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [-0.05428596277773348, -0.0021424861010735947],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-8.6, 1.6],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [-8.6, 1.6],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [-7.369, 14.838],
            "fixed": false
          },
          {
            "id": "p7",
            "pos": [-6.0, 25.408],
            "fixed": false
          },
          {
            "id": "p8",
            "pos": [-6.0, 52.075],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "s1",
            "type": "spline",
            "pts": [3, 4, 5, 6],
            "control": true,
            "degree": 3,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 7,
            "a": 8,
            "b": 6,
            "construction": false,
            "reversed": true
          },
          {
            "id": "s2",
            "type": "spline",
            "pts": [9, 10, 11, 12],
            "control": true,
            "degree": 3,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "a": 1,
          "l": 1,
          "p": 8,
          "s": 2
        }
      }
    },
    {
      "id": 5,
      "name": "LoftS4",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [44.178, 0.0, 0.0],
          "x_dir": [0.0, 1.0, 0.0],
          "y_dir": [0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [-4.25, 52.075],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [4.25, 52.075],
            "fixed": false
          },
          {
            "id": "p1",
            "pos": [4.25, 52.075],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [4.25, 25.408],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [4.808, 14.352],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [7.118, 1.255],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [-0.0, 0.0006731902853097726],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-7.118, 1.255],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [-7.118, 1.255],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [-4.808, 14.352],
            "fixed": false
          },
          {
            "id": "p7",
            "pos": [-4.25, 25.408],
            "fixed": false
          },
          {
            "id": "p8",
            "pos": [-4.25, 52.075],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "s1",
            "type": "spline",
            "pts": [3, 4, 5, 6],
            "control": true,
            "degree": 3,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 7,
            "a": 8,
            "b": 6,
            "construction": false,
            "reversed": true
          },
          {
            "id": "s2",
            "type": "spline",
            "pts": [9, 10, 11, 12],
            "control": true,
            "degree": 3,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "a": 1,
          "l": 1,
          "p": 8,
          "s": 2
        }
      }
    },
    {
      "id": 6,
      "name": "Loft1",
      "suppressed": false,
      "body_names": [
        "StealthBarEndCore"
      ],
      "requested_body_names": [
        "StealthBarEndCore"
      ],
      "type": "loft",
      "sections": [
        {
          "sketch": 1,
          "profiles": {
            "type": "whole_boundaries",
            "profiles": [
              {
                "outer": [
                  "a1",
                  "l1",
                  "s1",
                  "s2"
                ],
                "holes": []
              }
            ]
          }
        },
        {
          "sketch": 2,
          "profiles": {
            "type": "whole_boundaries",
            "profiles": [
              {
                "outer": [
                  "a1",
                  "l1",
                  "s1",
                  "s2"
                ],
                "holes": []
              }
            ]
          }
        },
        {
          "sketch": 3,
          "profiles": {
            "type": "whole_boundaries",
            "profiles": [
              {
                "outer": [
                  "l1",
                  "s1",
                  "s2",
                  "s3"
                ],
                "holes": []
              }
            ]
          }
        },
        {
          "sketch": 4,
          "profiles": {
            "type": "whole_boundaries",
            "profiles": [
              {
                "outer": [
                  "a1",
                  "l1",
                  "s1",
                  "s2"
                ],
                "holes": []
              }
            ]
          }
        },
        {
          "sketch": 5,
          "profiles": {
            "type": "whole_boundaries",
            "profiles": [
              {
                "outer": [
                  "a1",
                  "l1",
                  "s1",
                  "s2"
                ],
                "holes": []
              }
            ]
          }
        }
      ],
      "operation": "new_body",
      "measured_spacing": true
    },
    {
      "id": 7,
      "name": "HornSideTrim",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [0.0, 0.0, 0.0],
          "x_dir": [1.0, 0.0, 0.0],
          "y_dir": [-0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.5, -14.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [21.7, -14.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [23.72999960279109, 5.7607166226434903e-8],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [39.201002754614024, 42.179986822582606],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [38.178003486204425, 47.074248944138475],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [34.44102010648983, 50.396188804731985],
            "fixed": false
          },
          {
            "id": "l6.end",
            "pos": [0.5, 2.0],
            "fixed": false
          },
          {
            "id": "p1",
            "pos": [29.103210956146203, 37.04900182580497],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [32.63604010783927, 40.80795553546034],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [33.55661894911701, 36.403124710446534],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [19.21339360130112, 50.39810600229756],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [14.437718641982853, 46.880988702459454],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [19.21276408837285, 45.39810604192622],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 8,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 9,
            "b": 4,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 5,
            "a": 4,
            "b": 6,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 6,
            "b": 11,
            "construction": false
          },
          {
            "id": "l6",
            "type": "line",
            "a": 12,
            "b": 7,
            "construction": false
          },
          {
            "id": "l7",
            "type": "line",
            "a": 7,
            "b": 1,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 10,
            "a": 9,
            "b": 8,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 13,
            "a": 11,
            "b": 12,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "tangent",
            "a": 2,
            "b": 8
          },
          {
            "id": "k2",
            "type": "tangent",
            "a": 3,
            "b": 8
          },
          {
            "id": "k3",
            "type": "radius",
            "c": 8,
            "value": 4.5,
            "param": "d1"
          },
          {
            "id": "k4",
            "type": "tangent",
            "a": 5,
            "b": 9
          },
          {
            "id": "k5",
            "type": "tangent",
            "a": 6,
            "b": 9
          },
          {
            "id": "k6",
            "type": "radius",
            "c": 9,
            "value": 5.0,
            "param": "d2"
          }
        ],
        "counters": {
          "a": 3,
          "k": 6,
          "l": 7,
          "p": 4
        }
      }
    },
    {
      "id": 8,
      "name": "Extrude1",
      "suppressed": false,
      "param_names": [
        "d3"
      ],
      "type": "extrude",
      "sketch": 7,
      "profiles": {
        "type": "curves",
        "loops": [
          [
            "l1",
            "l2",
            "l3",
            "a2",
            "l4",
            "a1",
            "l5",
            "a3",
            "l6",
            "l7"
          ]
        ],
        "sides": [
          [
            {
              "curve": "a1",
              "side": "inside"
            },
            {
              "curve": "a2",
              "side": "outside"
            },
            {
              "curve": "a3",
              "side": "inside"
            },
            {
              "curve": "l1",
              "side": "left"
            },
            {
              "curve": "l2",
              "side": "left"
            },
            {
              "curve": "l3",
              "side": "left"
            },
            {
              "curve": "l4",
              "side": "left"
            },
            {
              "curve": "l5",
              "side": "left"
            },
            {
              "curve": "l6",
              "side": "left"
            },
            {
              "curve": "l7",
              "side": "left"
            }
          ]
        ]
      },
      "extent": {
        "distance": "30",
        "convention": "total_distance",
        "direction": "symmetric"
      },
      "operation": "intersect",
      "targets": [
        "StealthBarEndCore"
      ]
    },
    {
      "id": 10,
      "name": "ShellProfile",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [0.0, 0.0, 0.0],
          "x_dir": [1.0, 0.0, 0.0],
          "y_dir": [0.0, 1.0, 0.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-100.0, 9.25],
            "fixed": true,
            "exprs": {
              "y": "sleeve_r - 0.7"
            }
          },
          {
            "id": "p2",
            "pos": [-99.3, 9.95],
            "fixed": true,
            "exprs": {
              "y": "sleeve_r"
            }
          },
          {
            "id": "corner1",
            "pos": [-98.05, 9.95],
            "fixed": true,
            "exprs": {
              "y": "sleeve_r"
            }
          },
          {
            "id": "corner2",
            "pos": [-98.55, 8.5],
            "fixed": true,
            "exprs": {
              "y": "oring_floor_r"
            }
          },
          {
            "id": "corner3",
            "pos": [-95.05, 8.5],
            "fixed": true,
            "exprs": {
              "y": "oring_floor_r"
            }
          },
          {
            "id": "corner4",
            "pos": [-95.55, 9.95],
            "fixed": true,
            "exprs": {
              "y": "sleeve_r"
            }
          },
          {
            "id": "p7",
            "pos": [0.0, 9.95],
            "fixed": true,
            "exprs": {
              "y": "sleeve_r"
            }
          },
          {
            "id": "corner5",
            "pos": [13.5, 11.85],
            "fixed": true,
            "exprs": {
              "y": "hub_r"
            }
          },
          {
            "id": "corner6",
            "pos": [-50.0, 8.399999999999999],
            "fixed": true,
            "exprs": {
              "y": "bore_rear_r"
            }
          },
          {
            "id": "p11",
            "pos": [-91.5, 8.399999999999999],
            "fixed": true,
            "exprs": {
              "y": "bore_rear_r"
            }
          },
          {
            "id": "l1.start",
            "pos": [-100.0, 7.0],
            "fixed": false
          },
          {
            "id": "l12.end",
            "pos": [-49.98481724602029, 1.5296883635879478e-7],
            "fixed": false
          },
          {
            "id": "l15.end",
            "pos": [-93.2, 7.0],
            "fixed": false
          },
          {
            "id": "p12",
            "pos": [-98.4988355674522, 9.95],
            "fixed": false
          },
          {
            "id": "p13",
            "pos": [-98.1963162133318, 9.52568298133779],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [-98.4988355674522, 9.629999999999999],
            "fixed": false
          },
          {
            "id": "p14",
            "pos": [-98.4036837866682, 8.924317018662208],
            "fixed": false
          },
          {
            "id": "p15",
            "pos": [-98.10116443254779, 8.5],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-98.10116443254779, 8.82],
            "fixed": false
          },
          {
            "id": "p16",
            "pos": [-95.4988355674522, 8.5],
            "fixed": false
          },
          {
            "id": "p17",
            "pos": [-95.1963162133318, 8.92431701866221],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [-95.4988355674522, 8.82],
            "fixed": false
          },
          {
            "id": "p18",
            "pos": [-95.4036837866682, 9.525682981337791],
            "fixed": false
          },
          {
            "id": "p19",
            "pos": [-95.10116443254779, 9.95],
            "fixed": false
          },
          {
            "id": "a4.center",
            "pos": [-95.10116443254779, 9.629999999999999],
            "fixed": false
          },
          {
            "id": "p22",
            "pos": [0.0, 9.95],
            "fixed": true,
            "exprs": {
              "y": "sleeve_r"
            }
          },
          {
            "id": "l17.end",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p23",
            "pos": [-49.99747411468052, 7.002530454909287],
            "fixed": false
          },
          {
            "id": "p24",
            "pos": [-51.397471827820766, 8.400000000000004],
            "fixed": false
          },
          {
            "id": "a6.center",
            "pos": [-51.39747182782077, 7.000000000000018],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 11,
            "b": 1,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 2,
            "b": 14,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 15,
            "b": 17,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 18,
            "b": 20,
            "construction": false
          },
          {
            "id": "l6",
            "type": "line",
            "a": 21,
            "b": 23,
            "construction": false
          },
          {
            "id": "l7",
            "type": "line",
            "a": 24,
            "b": 7,
            "construction": false
          },
          {
            "id": "l13",
            "type": "line",
            "a": 12,
            "b": 28,
            "construction": false
          },
          {
            "id": "l14",
            "type": "line",
            "a": 29,
            "b": 10,
            "construction": false
          },
          {
            "id": "l15",
            "type": "line",
            "a": 10,
            "b": 13,
            "construction": false
          },
          {
            "id": "l16",
            "type": "line",
            "a": 13,
            "b": 11,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 16,
            "a": 15,
            "b": 14,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 19,
            "a": 17,
            "b": 18,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 22,
            "a": 20,
            "b": 21,
            "construction": false
          },
          {
            "id": "a4",
            "type": "arc",
            "c": 25,
            "a": 24,
            "b": 23,
            "construction": false
          },
          {
            "id": "l17",
            "type": "line",
            "a": 26,
            "b": 27,
            "construction": false
          },
          {
            "id": "l18",
            "type": "line",
            "a": 27,
            "b": 12,
            "construction": false
          },
          {
            "id": "a6",
            "type": "arc",
            "c": 30,
            "a": 28,
            "b": 29,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "point_on_curve",
            "p": 3,
            "c": 2
          },
          {
            "id": "k2",
            "type": "point_on_curve",
            "p": 3,
            "c": 3
          },
          {
            "id": "k3",
            "type": "tangent",
            "a": 2,
            "b": 11
          },
          {
            "id": "k4",
            "type": "tangent",
            "a": 3,
            "b": 11
          },
          {
            "id": "k5",
            "type": "radius",
            "c": 11,
            "value": 0.32,
            "param": "d5"
          },
          {
            "id": "k6",
            "type": "point_on_curve",
            "p": 4,
            "c": 3
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 4,
            "c": 4
          },
          {
            "id": "k8",
            "type": "tangent",
            "a": 3,
            "b": 12
          },
          {
            "id": "k9",
            "type": "tangent",
            "a": 4,
            "b": 12
          },
          {
            "id": "k10",
            "type": "radius",
            "c": 12,
            "value": 0.32,
            "param": "d6"
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 4
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 5,
            "c": 5
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 4,
            "b": 13
          },
          {
            "id": "k14",
            "type": "tangent",
            "a": 5,
            "b": 13
          },
          {
            "id": "k15",
            "type": "radius",
            "c": 13,
            "value": 0.32,
            "param": "d7"
          },
          {
            "id": "k16",
            "type": "point_on_curve",
            "p": 6,
            "c": 5
          },
          {
            "id": "k17",
            "type": "point_on_curve",
            "p": 6,
            "c": 6
          },
          {
            "id": "k18",
            "type": "tangent",
            "a": 5,
            "b": 14
          },
          {
            "id": "k19",
            "type": "tangent",
            "a": 6,
            "b": 14
          },
          {
            "id": "k20",
            "type": "radius",
            "c": 14,
            "value": 0.32,
            "param": "d8"
          },
          {
            "id": "k26",
            "type": "coincident",
            "p": 0,
            "q": 27
          },
          {
            "id": "k27",
            "type": "point_on_curve",
            "p": 9,
            "c": 7
          },
          {
            "id": "k28",
            "type": "point_on_curve",
            "p": 9,
            "c": 8
          },
          {
            "id": "k29",
            "type": "tangent",
            "a": 7,
            "b": 17
          },
          {
            "id": "k30",
            "type": "tangent",
            "a": 8,
            "b": 17
          },
          {
            "id": "k31",
            "type": "radius",
            "c": 17,
            "value": 1.4,
            "param": "d16"
          }
        ],
        "counters": {
          "a": 6,
          "corner": 6,
          "k": 31,
          "l": 18,
          "p": 24
        }
      }
    },
    {
      "id": 11,
      "name": "Revolve1",
      "suppressed": false,
      "body_names": [
        "SleeveHead"
      ],
      "requested_body_names": [
        "SleeveHead"
      ],
      "param_names": [
        "d9"
      ],
      "type": "revolve",
      "sketch": 10,
      "profiles": {
        "type": "curves",
        "loops": [
          [
            "l1",
            "a6",
            "l16",
            "l15",
            "l14",
            "l13",
            "l18",
            "l17",
            "l7",
            "a4",
            "l6",
            "a3",
            "l5",
            "a2",
            "l4",
            "a1",
            "l3",
            "l2"
          ]
        ]
      },
      "axis": {
        "type": "world",
        "axis": "X"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true,
      "join_profile_curves": true
    },
    {
      "id": 175,
      "name": "HullS0",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [0.0, 0.0, 0.0],
          "x_dir": [0.0, 1.0, 0.0],
          "y_dir": [0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [0.0, 11.75],
            "fixed": true,
            "exprs": {
              "y": "hub_r"
            }
          },
          {
            "id": "p2",
            "pos": [5.875, 10.17579375],
            "fixed": true,
            "exprs": {
              "x": "hub_r * 0.5",
              "y": "hub_r * 0.866025"
            }
          },
          {
            "id": "p3",
            "pos": [10.17579375, 5.875],
            "fixed": true,
            "exprs": {
              "x": "hub_r * 0.866025",
              "y": "hub_r * 0.5"
            }
          },
          {
            "id": "p4",
            "pos": [11.75, 0.0],
            "fixed": true,
            "exprs": {
              "x": "hub_r"
            }
          },
          {
            "id": "p5",
            "pos": [10.17579375, -5.875],
            "fixed": true,
            "exprs": {
              "x": "hub_r * 0.866025",
              "y": "-hub_r * 0.5"
            }
          },
          {
            "id": "p6",
            "pos": [7.552759, -9.001017],
            "fixed": true,
            "exprs": {
              "x": "hub_r * 0.642788",
              "y": "-hub_r * 0.766044"
            }
          },
          {
            "id": "p7",
            "pos": [4.0187349999999995, -11.04139275],
            "fixed": true,
            "exprs": {
              "x": "hub_r * 0.34202",
              "y": "-hub_r * 0.939693"
            }
          },
          {
            "id": "p8",
            "pos": [0.0, -11.75],
            "fixed": true,
            "exprs": {
              "y": "-hub_r"
            }
          },
          {
            "id": "p9",
            "pos": [-4.0187349999999995, -11.04139275],
            "fixed": true,
            "exprs": {
              "x": "-hub_r * 0.34202",
              "y": "-hub_r * 0.939693"
            }
          },
          {
            "id": "p10",
            "pos": [-7.552759, -9.001017],
            "fixed": true,
            "exprs": {
              "x": "-hub_r * 0.642788",
              "y": "-hub_r * 0.766044"
            }
          },
          {
            "id": "p11",
            "pos": [-10.17579375, -5.875],
            "fixed": true,
            "exprs": {
              "x": "-hub_r * 0.866025",
              "y": "-hub_r * 0.5"
            }
          },
          {
            "id": "p12",
            "pos": [-11.75, 0.0],
            "fixed": true,
            "exprs": {
              "x": "-hub_r"
            }
          },
          {
            "id": "p13",
            "pos": [-10.17579375, 5.875],
            "fixed": true,
            "exprs": {
              "x": "-hub_r * 0.866025",
              "y": "hub_r * 0.5"
            }
          },
          {
            "id": "p14",
            "pos": [-5.875, 10.17579375],
            "fixed": true,
            "exprs": {
              "x": "-hub_r * 0.5",
              "y": "hub_r * 0.866025"
            }
          }
        ],
        "curves": [
          {
            "id": "s1",
            "type": "spline",
            "pts": [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 1],
            "degree": 3,
            "periodic": true,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "p": 14,
          "s": 1
        }
      }
    },
    {
      "id": 176,
      "name": "HullS1",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [3.0, 0.0, 0.0],
          "x_dir": [0.0, 1.0, 0.0],
          "y_dir": [0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [0.0, 11.75],
            "fixed": true,
            "exprs": {
              "y": "hub_r"
            }
          },
          {
            "id": "p2",
            "pos": [5.875, 10.17579375],
            "fixed": true,
            "exprs": {
              "x": "hub_r * 0.5",
              "y": "hub_r * 0.866025"
            }
          },
          {
            "id": "p3",
            "pos": [10.17579375, 5.875],
            "fixed": true,
            "exprs": {
              "x": "hub_r * 0.866025",
              "y": "hub_r * 0.5"
            }
          },
          {
            "id": "p4",
            "pos": [11.75, 0.0],
            "fixed": true,
            "exprs": {
              "x": "hub_r"
            }
          },
          {
            "id": "p5",
            "pos": [10.17579375, -5.875],
            "fixed": true,
            "exprs": {
              "x": "hub_r * 0.866025",
              "y": "-hub_r * 0.5"
            }
          },
          {
            "id": "p6",
            "pos": [7.552759, -9.001017],
            "fixed": true,
            "exprs": {
              "x": "hub_r * 0.642788",
              "y": "-hub_r * 0.766044"
            }
          },
          {
            "id": "p7",
            "pos": [4.0187349999999995, -11.04139275],
            "fixed": true,
            "exprs": {
              "x": "hub_r * 0.34202",
              "y": "-hub_r * 0.939693"
            }
          },
          {
            "id": "p8",
            "pos": [0.0, -11.75],
            "fixed": true,
            "exprs": {
              "y": "-hub_r"
            }
          },
          {
            "id": "p9",
            "pos": [-4.0187349999999995, -11.04139275],
            "fixed": true,
            "exprs": {
              "x": "-hub_r * 0.34202",
              "y": "-hub_r * 0.939693"
            }
          },
          {
            "id": "p10",
            "pos": [-7.552759, -9.001017],
            "fixed": true,
            "exprs": {
              "x": "-hub_r * 0.642788",
              "y": "-hub_r * 0.766044"
            }
          },
          {
            "id": "p11",
            "pos": [-10.17579375, -5.875],
            "fixed": true,
            "exprs": {
              "x": "-hub_r * 0.866025",
              "y": "-hub_r * 0.5"
            }
          },
          {
            "id": "p12",
            "pos": [-11.75, 0.0],
            "fixed": true,
            "exprs": {
              "x": "-hub_r"
            }
          },
          {
            "id": "p13",
            "pos": [-10.17579375, 5.875],
            "fixed": true,
            "exprs": {
              "x": "-hub_r * 0.866025",
              "y": "hub_r * 0.5"
            }
          },
          {
            "id": "p14",
            "pos": [-5.875, 10.17579375],
            "fixed": true,
            "exprs": {
              "x": "-hub_r * 0.5",
              "y": "hub_r * 0.866025"
            }
          }
        ],
        "curves": [
          {
            "id": "s1",
            "type": "spline",
            "pts": [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 1],
            "degree": 3,
            "periodic": true,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "p": 14,
          "s": 1
        }
      }
    },
    {
      "id": 177,
      "name": "HullS2",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [13.5, 0.0, 0.0],
          "x_dir": [0.0, 1.0, 0.0],
          "y_dir": [0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [0.0, 11.75],
            "fixed": true,
            "exprs": {
              "y": "hub_r"
            }
          },
          {
            "id": "p2",
            "pos": [5.875, 10.17579375],
            "fixed": true,
            "exprs": {
              "x": "hub_r * 0.5",
              "y": "hub_r * 0.866025"
            }
          },
          {
            "id": "p3",
            "pos": [10.17579375, 5.875],
            "fixed": true,
            "exprs": {
              "x": "hub_r * 0.866025",
              "y": "hub_r * 0.5"
            }
          },
          {
            "id": "p4",
            "pos": [11.75, 0.0],
            "fixed": true,
            "exprs": {
              "x": "hub_r"
            }
          },
          {
            "id": "p5",
            "pos": [11.456249999999999, -5.875],
            "fixed": true,
            "exprs": {
              "x": "hub_r * 0.975",
              "y": "-hub_r * 0.5"
            }
          },
          {
            "id": "p6",
            "pos": [10.51625, -8.87125],
            "fixed": true,
            "exprs": {
              "x": "hub_r * 0.895",
              "y": "-hub_r * 0.755"
            }
          },
          {
            "id": "p7",
            "pos": [6.4625, -11.33875],
            "fixed": true,
            "exprs": {
              "x": "hub_r * 0.55",
              "y": "-hub_r * 0.965"
            }
          },
          {
            "id": "p8",
            "pos": [0.0, -11.75],
            "fixed": true,
            "exprs": {
              "y": "-hub_r"
            }
          },
          {
            "id": "p9",
            "pos": [-6.4625, -11.33875],
            "fixed": true,
            "exprs": {
              "x": "-hub_r * 0.55",
              "y": "-hub_r * 0.965"
            }
          },
          {
            "id": "p10",
            "pos": [-10.51625, -8.87125],
            "fixed": true,
            "exprs": {
              "x": "-hub_r * 0.895",
              "y": "-hub_r * 0.755"
            }
          },
          {
            "id": "p11",
            "pos": [-11.456249999999999, -5.875],
            "fixed": true,
            "exprs": {
              "x": "-hub_r * 0.975",
              "y": "-hub_r * 0.5"
            }
          },
          {
            "id": "p12",
            "pos": [-11.75, 0.0],
            "fixed": true,
            "exprs": {
              "x": "-hub_r"
            }
          },
          {
            "id": "p13",
            "pos": [-10.17579375, 5.875],
            "fixed": true,
            "exprs": {
              "x": "-hub_r * 0.866025",
              "y": "hub_r * 0.5"
            }
          },
          {
            "id": "p14",
            "pos": [-5.875, 10.17579375],
            "fixed": true,
            "exprs": {
              "x": "-hub_r * 0.5",
              "y": "hub_r * 0.866025"
            }
          }
        ],
        "curves": [
          {
            "id": "s1",
            "type": "spline",
            "pts": [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 1],
            "degree": 3,
            "periodic": true,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "p": 14,
          "s": 1
        }
      }
    },
    {
      "id": 178,
      "name": "HullS3",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [26.076, 0.0, 0.0],
          "x_dir": [0.0, 1.0, 0.0],
          "y_dir": [0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [0.0, 10.35],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [5.175, 8.9633],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [8.9633, 5.175],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [10.35, 0.0],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [8.9633, -5.175],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [6.6528, -7.9285],
            "fixed": false
          },
          {
            "id": "p7",
            "pos": [3.5399, -9.7258],
            "fixed": false
          },
          {
            "id": "p8",
            "pos": [0.0, -10.35],
            "fixed": false
          },
          {
            "id": "p9",
            "pos": [-3.5399, -9.7258],
            "fixed": false
          },
          {
            "id": "p10",
            "pos": [-6.6528, -7.9285],
            "fixed": false
          },
          {
            "id": "p11",
            "pos": [-8.9633, -5.175],
            "fixed": false
          },
          {
            "id": "p12",
            "pos": [-10.35, 0.0],
            "fixed": false
          },
          {
            "id": "p13",
            "pos": [-8.9633, 5.175],
            "fixed": false
          },
          {
            "id": "p14",
            "pos": [-5.175, 8.9633],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "s1",
            "type": "spline",
            "pts": [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 1],
            "degree": 3,
            "periodic": true,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "p": 14,
          "s": 1
        }
      }
    },
    {
      "id": 179,
      "name": "HullS4",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [36.4, 0.0, 0.0],
          "x_dir": [0.0, 1.0, 0.0],
          "y_dir": [0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [0.0, 8.7],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [4.35, 7.534452784503632],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [7.534452784503632, 4.35],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [8.7, 0.0],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [7.534452784503632, -4.35],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [5.592225181598063, -6.664558111380145],
            "fixed": false
          },
          {
            "id": "p7",
            "pos": [2.9755895883777237, -8.175366828087165],
            "fixed": false
          },
          {
            "id": "p8",
            "pos": [0.0, -8.7],
            "fixed": false
          },
          {
            "id": "p9",
            "pos": [-2.9755895883777237, -8.175366828087165],
            "fixed": false
          },
          {
            "id": "p10",
            "pos": [-5.592225181598063, -6.664558111380145],
            "fixed": false
          },
          {
            "id": "p11",
            "pos": [-7.534452784503632, -4.35],
            "fixed": false
          },
          {
            "id": "p12",
            "pos": [-8.7, 0.0],
            "fixed": false
          },
          {
            "id": "p13",
            "pos": [-7.534452784503632, 4.35],
            "fixed": false
          },
          {
            "id": "p14",
            "pos": [-4.35, 7.534452784503632],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "s1",
            "type": "spline",
            "pts": [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 1],
            "degree": 3,
            "periodic": true,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "p": 14,
          "s": 1
        }
      }
    },
    {
      "id": 180,
      "name": "Loft3",
      "suppressed": false,
      "body_names": [
        "UnifiedHull"
      ],
      "requested_body_names": [
        "UnifiedHull"
      ],
      "type": "loft",
      "sections": [
        {
          "sketch": 175,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 176,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 177,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 178,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 179,
          "profiles": {
            "type": "all"
          }
        }
      ],
      "operation": "new_body",
      "measured_spacing": true
    },
    {
      "id": 181,
      "name": "Combine8",
      "suppressed": false,
      "name_kept_by": [],
      "type": "combine",
      "target": "SleeveHead",
      "tools": [
        "UnifiedHull"
      ],
      "operation": "join",
      "keep_tools": false
    },
    {
      "id": 12,
      "name": "Combine1",
      "suppressed": false,
      "name_kept_by": [],
      "type": "combine",
      "target": "StealthBarEndCore",
      "tools": [
        "SleeveHead"
      ],
      "operation": "join",
      "keep_tools": false
    },
    {
      "id": 186,
      "name": "HornFrontBeakFillet",
      "suppressed": false,
      "param_names": [
        "d78"
      ],
      "type": "fillet",
      "edges": [
        [26.5, 6.8, 22.0],
        [26.5, -6.8, 22.0],
        [7.5, 7.2, 22.0],
        [7.5, -7.2, 22.0],
        [27.0, 5.8, 50.396],
        [27.0, -5.8, 50.396]
      ],
      "radius": "2.0",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 13,
      "name": "Sphere1",
      "suppressed": false,
      "param_names": [
        "d10"
      ],
      "participants": [
        "StealthBarEndCore"
      ],
      "name_kept_by": [],
      "type": "sphere",
      "center": [37.9, 0.0, 0.0],
      "radius": "7.25",
      "operation": "cut"
    },
    {
      "id": 250,
      "name": "SpoolUnifiedSketch",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [0.0, 0.0, -4.2],
          "x_dir": [1.0, 0.0, 0.0],
          "y_dir": [0.0, 1.0, 0.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [21.21945593937811, 2.1],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [21.21945593937811, -2.1],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [24.5, -2.1],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [24.5, 2.1],
            "fixed": false
          },
          {
            "id": "c_spool",
            "pos": [13.5, 0.0],
            "fixed": false
          },
          {
            "id": "c_tail",
            "pos": [24.5, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 5,
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 6,
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 4,
            "b": 1,
            "construction": false
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 5,
            "r": 6.0,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "a": 2,
          "c": 1,
          "l": 2,
          "p": 6
        }
      }
    },
    {
      "id": 251,
      "name": "SpoolUnifiedPocket",
      "suppressed": false,
      "param_names": [
        "d26"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 250,
      "profiles": {
        "type": "whole_boundaries",
        "profiles": [
          {
            "outer": [
              "a1",
              "a2",
              "l1",
              "l2"
            ],
            "holes": [
              [
                "c1"
              ]
            ]
          }
        ]
      },
      "extent": {
        "distance": "10",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut",
      "targets": [
        "StealthBarEndCore"
      ]
    },
    {
      "id": 270,
      "name": "SpoolKeywayVertFillet",
      "suppressed": false,
      "param_names": [
        "d28"
      ],
      "type": "fillet",
      "edges": [
        [21.22, 2.1, -7.5],
        [21.22, -2.1, -7.5]
      ],
      "radius": "1.0",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 271,
      "name": "SpoolCeilingFillet",
      "suppressed": false,
      "param_names": [
        "d52"
      ],
      "type": "fillet",
      "edges": [
        [13.5, 8.0, -4.2],
        [13.5, 6.0, -4.2]
      ],
      "radius": "0.75",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 19,
      "name": "HornPocketPos",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [0.0, 4.0, 0.0],
          "x_dir": [1.0, 0.0, 0.0],
          "y_dir": [-0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [11.1, 9.399999999999999],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [18.3, 9.399999999999999],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [20.481118545992448, 11.312385869040133],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [24.532835041811314, 42.0385326082183],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [22.550000000000008, 44.3],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [21.150000000000006, 44.300000000000004],
            "fixed": false
          },
          {
            "id": "p7",
            "pos": [19.060511366582432, 42.7885036316671],
            "fixed": false
          },
          {
            "id": "p8",
            "pos": [9.010511366582431, 12.2885036316671],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [18.3, 11.6],
            "fixed": false
          },
          {
            "id": "a4.center",
            "pos": [22.55, 42.3],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [21.15, 42.1],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [11.1, 11.6],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 9,
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "a4",
            "type": "arc",
            "c": 10,
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 11,
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 7,
            "b": 8,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 12,
            "a": 8,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "a": 4,
          "l": 4,
          "p": 12
        }
      }
    },
    {
      "id": 20,
      "name": "Extrude4",
      "suppressed": false,
      "param_names": [
        "d18"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 19,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "12",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut",
      "targets": [
        "StealthBarEndCore"
      ]
    },
    {
      "id": 21,
      "name": "HornPocketNeg",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [0.0, -4.0, 0.0],
          "x_dir": [1.0, 0.0, 0.0],
          "y_dir": [-0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [11.1, 9.399999999999999],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [18.3, 9.399999999999999],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [20.481118545992448, 11.312385869040133],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [24.532835041811314, 42.0385326082183],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [22.550000000000008, 44.3],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [21.150000000000006, 44.300000000000004],
            "fixed": false
          },
          {
            "id": "p7",
            "pos": [19.060511366582432, 42.7885036316671],
            "fixed": false
          },
          {
            "id": "p8",
            "pos": [9.010511366582431, 12.2885036316671],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [18.3, 11.6],
            "fixed": false
          },
          {
            "id": "a4.center",
            "pos": [22.55, 42.3],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [21.15, 42.1],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [11.1, 11.6],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 9,
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "a4",
            "type": "arc",
            "c": 10,
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 11,
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 7,
            "b": 8,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 12,
            "a": 8,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "a": 4,
          "l": 4,
          "p": 12
        }
      }
    },
    {
      "id": 22,
      "name": "Extrude5",
      "suppressed": false,
      "param_names": [
        "d22"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 21,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "12",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "cut",
      "targets": [
        "StealthBarEndCore"
      ]
    },
    {
      "id": 23,
      "name": "HornPocketFloorFillet",
      "suppressed": false,
      "param_names": [
        "d23"
      ],
      "type": "fillet",
      "edges": [
        [14.0, 4.0, 5.9],
        [14.0, -4.0, 5.9]
      ],
      "radius": "1.0",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 24,
      "name": "HornTunnelPath",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XY"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          }
        ],
        "curves": [],
        "constraints": [],
        "wires": [
          {
            "id": "w1",
            "pts": [
              [6.5, 0.0, -14.0],
              [6.5, 0.0, -13.136363636363637],
              [6.5, 0.0, -12.272727272727273],
              [6.5, 0.0, -11.40909090909091],
              [6.5, 0.0, -10.545454545454545],
              [6.5, 0.0, -9.681818181818182],
              [6.5, 0.0, -8.818181818181818],
              [6.5, 0.0, -7.954545454545454],
              [6.5, 0.0, -7.090909090909091],
              [6.5, 0.0, -6.2272727272727275],
              [6.5, 0.0, -5.363636363636363],
              [6.5, 0.0, -4.5],
              [6.522366898148149, 0.0, -4.216290509259259],
              [6.534490740740741, 0.0, -3.945601851851852],
              [6.5414062500000005, 0.0, -3.68359375],
              [6.548148148148149, 0.0, -3.425925925925926],
              [6.5597511574074066, 0.0, -3.1682581018518516],
              [6.581250000000001, 0.0, -2.90625],
              [6.617679398148148, 0.0, -2.635561342592592],
              [6.674074074074074, 0.0, -2.351851851851852],
              [6.75546875, 0.0, -2.05078125],
              [6.866898148148149, 0.0, -1.728009259259259],
              [7.013396990740741, 0.0, -1.3791956018518523],
              [7.199999999999999, 0.0, -1.0],
              [7.431050347222222, 0.0, -0.6137907986111112],
              [7.703819444444445, 0.0, -0.24017361111111118],
              [8.012734374999999, 0.0, 0.13083593749999997],
              [8.352222222222222, 0.0, 0.5092222222222221],
              [8.716710069444446, 0.0, 0.9049696180555556],
              [9.100624999999999, 0.0, 1.3280625],
              [9.498394097222222, 0.0, 1.7884852430555558],
              [9.904444444444445, 0.0, 2.296222222222222],
              [10.313203125, 0.0, 2.8612578125],
              [10.719097222222222, 0.0, 3.493576388888889],
              [11.116553819444444, 0.0, 4.203162326388888],
              [11.5, 0.0, 5.0],
              [11.879979745370372, 0.0, 5.905074942129629],
              [12.269282407407408, 0.0, 6.920849537037037],
              [12.665703125000002, 0.0, 8.029523437500002],
              [13.067037037037037, 0.0, 9.213296296296297],
              [13.471079282407409, 0.0, 10.454367766203704],
              [13.875625000000001, 0.0, 11.734937500000001],
              [14.278469328703705, 0.0, 13.037205150462965],
              [14.677407407407406, 0.0, 14.343370370370373],
              [15.070234375, 0.0, 15.635632812499999],
              [15.454745370370372, 0.0, 16.896192129629632],
              [15.828735532407405, 0.0, 18.10724797453704],
              [16.189999999999998, 0.0, 19.251000000000005],
              [16.53977430555556, 0.0, 20.345513020833334],
              [16.88125, 0.0, 21.421701388888888],
              [17.215156250000003, 0.0, 22.481039062500003],
              [17.542222222222225, 0.0, 23.525000000000002],
              [17.863177083333333, 0.0, 24.555058159722222],
              [18.17875, 0.0, 25.5726875],
              [18.489670138888894, 0.0, 26.579361979166666],
              [18.796666666666667, 0.0, 27.576555555555554],
              [19.10046875, 0.0, 28.565742187499996],
              [19.401805555555562, 0.0, 29.548395833333334],
              [19.70140625, 0.0, 30.525990451388886],
              [20.000000000000004, 0.0, 31.5],
              [20.302175636574074, 0.0, 32.47552575231481],
              [20.610057870370373, 0.0, 33.45420601851852],
              [20.9206796875, 0.0, 34.432320312499996],
              [21.231074074074076, 0.0, 35.40614814814815],
              [21.538274016203705, 0.0, 36.371969039351846],
              [21.8393125, 0.0, 37.3260625],
              [22.131222511574077, 0.0, 38.26470804398147],
              [22.411037037037033, 0.0, 39.184185185185186],
              [22.675789062499994, 0.0, 40.08077343749999],
              [22.922511574074075, 0.0, 40.95075231481482],
              [23.148237557870367, 0.0, 41.790401331018515],
              [23.349999999999994, 0.0, 42.596000000000004],
              [23.526622974537037, 0.0, 43.368387731481484],
              [23.680594907407407, 0.0, 44.1121574074074],
              [23.814445312500002, 0.0, 44.82921875],
              [23.930703703703706, 0.0, 45.52148148148148],
              [24.03189959490741, 0.0, 46.19085532407407],
              [24.120562500000005, 0.0, 46.83925],
              [24.199221932870373, 0.0, 47.46857523148148],
              [24.27040740740741, 0.0, 48.080740740740744],
              [24.336648437500003, 0.0, 48.67765625],
              [24.400474537037045, 0.0, 49.26123148148149],
              [24.464415219907416, 0.0, 49.8333761574074],
              [24.53100000000001, 0.0, 50.396],
              [24.59650434027778, 0.0, 50.95772222222222],
              [24.65579861111111, 0.0, 51.52194444444444],
              [24.709304687499998, 0.0, 52.08275],
              [24.75744444444444, 0.0, 52.63422222222222],
              [24.80063975694444, 0.0, 53.17044444444444],
              [24.839312500000002, 0.0, 53.6855],
              [24.87388454861111, 0.0, 54.173472222222216],
              [24.904777777777774, 0.0, 54.62844444444444],
              [24.932414062499994, 0.0, 55.04449999999999],
              [24.957215277777774, 0.0, 55.415722222222215],
              [24.979603298611103, 0.0, 55.736194444444436],
              [24.999999999999993, 0.0, 55.999999999999986]
            ],
            "space": "component",
            "fit": [
              [6.5, 0.0, -14.0],
              [6.5, 0.0, -8.0],
              [6.5, 0.0, -4.5],
              [7.2, 0.0, -1.0],
              [11.5, 0.0, 5.0],
              [16.19, 0.0, 19.251],
              [20.0, 0.0, 31.5],
              [23.35, 0.0, 42.596],
              [24.531, 0.0, 50.396],
              [25.0, 0.0, 56.0]
            ]
          }
        ],
        "wires_joined": true,
        "counters": {
          "w": 1
        },
        "view": {
          "three_d": true,
          "no_plane_chosen": true
        }
      }
    },
    {
      "id": 25,
      "name": "Pipe1",
      "suppressed": false,
      "param_names": [
        "d24"
      ],
      "name_kept_by": [],
      "type": "pipe",
      "path_sketch": 24,
      "path": [
        "w1"
      ],
      "diameter": "channel_dia",
      "operation": "cut",
      "targets": [
        "StealthBarEndCore"
      ]
    },
    {
      "id": 28,
      "name": "HornTunnelTopFillet",
      "suppressed": false,
      "param_names": [
        "d27"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.0, -12.20336144717326, -11.769361672404969],
          "max": [43.17799998875212, 12.203361447173263, 52.074175758089254]
        }
      ],
      "edge_names": [
        "F25:side|F8:side:l5"
      ],
      "type": "fillet",
      "edges": [
        [24.531, 2.1, 50.396]
      ],
      "radius": "1.2",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 100,
      "name": "HornPocketText",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [17.18, 4.0, 24.87],
          "x_dir": [0.29237147547099257, 0.0, 0.9563048260522975],
          "y_dir": [0.9563048260522975, 0.0, -0.29237147547099257]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-10.892831795599719, 0.9342796309439321],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p2",
            "pos": [-10.892831795599719, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p3",
            "pos": [-11.216465578424415, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p4",
            "pos": [-11.216465578424415, 0.9342796309439321],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p5",
            "pos": [-12.040880056777858, 0.9342796309439321],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p6",
            "pos": [-12.040880056777858, 1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p7",
            "pos": [-10.068417317246276, 1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p8",
            "pos": [-10.068417317246276, 0.9342796309439321],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p9",
            "pos": [-7.84556422995032, 0.47778566359119945],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p10",
            "pos": [-8.067849538679916, -0.06387508871540093],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p11",
            "pos": [-7.84556422995032, 0.13711852377572753],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p12",
            "pos": [-8.67168204400284, -0.2648687012065294],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p13",
            "pos": [-8.290134847409512, -0.2648687012065294],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p14",
            "pos": [-9.376863023420867, -0.2648687012065294],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p15",
            "pos": [-9.376863023420867, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p16",
            "pos": [-9.702200141944642, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p17",
            "pos": [-9.702200141944642, 1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p18",
            "pos": [-8.692122072391768, 1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p19",
            "pos": [-8.066997870830377, 1.010929737402413],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p20",
            "pos": [-8.288431511710433, 1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p21",
            "pos": [-7.84556422995032, 0.8218594748048262],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p22",
            "pos": [-8.172604684173173, 0.4743789921930448],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p23",
            "pos": [-8.731298793470547, 0.9393896380411639],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p24",
            "pos": [-8.172604684173173, 0.9393896380411639],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p25",
            "pos": [-9.376863023420867, 0.9393896380411639],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p26",
            "pos": [-9.376863023420867, -0.007665010645848014],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p27",
            "pos": [-8.71767210787793, -0.007665010645848014],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p28",
            "pos": [-8.172604684173173, -0.007665010645848014],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p29",
            "pos": [-5.777714691270406, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p30",
            "pos": [-6.736692689850959, -0.04173172462739516],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p31",
            "pos": [-7.050106458481193, -0.28019872249822564],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p32",
            "pos": [-7.050106458481193, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p33",
            "pos": [-7.375443577004969, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p34",
            "pos": [-7.375443577004969, 1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p35",
            "pos": [-7.050106458481193, 1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p36",
            "pos": [-7.050106458481193, -0.0025550035486159306],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p37",
            "pos": [-5.893541518807666, 1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p38",
            "pos": [-5.51029098651526, 1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p39",
            "pos": [-6.532292405961676, 0.15755855216465586],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p40",
            "pos": [-5.3740241305890715, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p41",
            "pos": [-3.1920511000709735, -0.5237757274662881],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p42",
            "pos": [-3.425408090844572, -1.0220014194464158],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p43",
            "pos": [-3.1920511000709735, -0.8440028388928318],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p44",
            "pos": [-4.074378992193046, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p45",
            "pos": [-3.65876508161817, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p46",
            "pos": [-5.048687012065296, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p47",
            "pos": [-5.048687012065296, 1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p48",
            "pos": [-4.176579134137688, 1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p49",
            "pos": [-3.331724627395317, 0.6174591909155429],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p50",
            "pos": [-3.331724627395317, 1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p51",
            "pos": [-3.4509581263307325, 0.2597586941092975],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p52",
            "pos": [-3.331724627395317, 0.40454222853087307],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p53",
            "pos": [-3.7882185947480496, 0.06557842441447836],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p54",
            "pos": [-3.5701916252661476, 0.11497515968772176],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p55",
            "pos": [-3.3470546486870134, -0.12604684173172465],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p56",
            "pos": [-3.502058197303053, 0.03151171043293122],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p57",
            "pos": [-3.1920511000709735, -0.2836053938963804],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p58",
            "pos": [-3.65876508161817, 0.5782824698367637],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p59",
            "pos": [-3.7916252661462044, 0.8559261887863732],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p60",
            "pos": [-3.65876508161817, 0.7724627395315828],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p61",
            "pos": [-4.176579134137688, 0.9393896380411639],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p62",
            "pos": [-3.924485450674238, 0.9393896380411639],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p63",
            "pos": [-4.72334989354152, 0.9393896380411639],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p64",
            "pos": [-4.72334989354152, 0.17970191625266163],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p65",
            "pos": [-4.176579134137688, 0.17970191625266163],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p66",
            "pos": [-3.787366926898511, 0.2776437189496097],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p67",
            "pos": [-3.9159687721788514, 0.17970191625266163],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p68",
            "pos": [-3.65876508161817, 0.375585521646558],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p69",
            "pos": [-3.520794889992904, -0.49822569198012767],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p70",
            "pos": [-4.11696238466998, -0.0740951029098651],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p71",
            "pos": [-3.520794889992904, -0.0740951029098651],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p72",
            "pos": [-4.72334989354152, -0.0740951029098651],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p73",
            "pos": [-4.72334989354152, -0.9393896380411639],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p74",
            "pos": [-4.09141234918382, -0.9393896380411639],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p75",
            "pos": [-3.657061745919093, -0.8286728176011355],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p76",
            "pos": [-3.793328601845282, -0.9393896380411639],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p77",
            "pos": [-3.520794889992904, -0.7179559971611071],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p78",
            "pos": [-0.9947480482611804, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p79",
            "pos": [-1.357558552164658, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p80",
            "pos": [-2.0269694819020603, 0.6430092264017033],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p81",
            "pos": [-1.6999290276792074, 0.6430092264017033],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p82",
            "pos": [-1.2945351312987956, -0.5561391057487579],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p83",
            "pos": [-1.177004968062458, -0.9598296664300923],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p84",
            "pos": [-1.2723917672107898, -0.6242725337118523],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p85",
            "pos": [-1.1173882185947503, -0.7605393896380411],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p86",
            "pos": [-1.050958126330733, -0.5595457771469127],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p87",
            "pos": [-0.6319375443577027, 0.6430092264017033],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p88",
            "pos": [-0.306600425833927, 0.6430092264017033],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p89",
            "pos": [1.4921220723917659, -0.537402413058907],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p90",
            "pos": [1.2809084457061732, -1.0518097941802695],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p91",
            "pos": [1.4921220723917659, -0.8695528743789922],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p92",
            "pos": [0.6779276082327877, -1.234066713981547],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p93",
            "pos": [1.0696948190205806, -1.234066713981547],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p94",
            "pos": [0.09623846699786937, -1.069694819020582],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p95",
            "pos": [0.31341376863023274, -1.234066713981547],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p96",
            "pos": [-0.16181689141235064, -0.5833924769339957],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p97",
            "pos": [-0.12093683463449403, -0.9053229240596167],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p98",
            "pos": [0.15500354861603827, -0.5544357700496806],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p99",
            "pos": [0.6779276082327877, -0.9802696948190206],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p100",
            "pos": [0.21632363378282327, -0.9802696948190206],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p101",
            "pos": [1.041589779985804, -0.8661462029808374],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p102",
            "pos": [0.9095812633073086, -0.9802696948190206],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p103",
            "pos": [1.1735982966642995, -0.5271823988644428],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p104",
            "pos": [1.1735982966642995, -0.7520227111426543],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p105",
            "pos": [1.0228530872959531, -0.22143364088005668],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p106",
            "pos": [1.1735982966642995, -0.33129879347054647],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p107",
            "pos": [0.5876508161816877, -0.11156848828956711],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p108",
            "pos": [0.8721078779276068, -0.11156848828956711],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p109",
            "pos": [0.41391057487579697, -0.11156848828956711],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p110",
            "pos": [0.41391057487579697, 0.15415188076650121],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p111",
            "pos": [0.5808374733853783, 0.15415188076650121],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p112",
            "pos": [0.9717530163236323, 0.2640170333569909],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p113",
            "pos": [0.8329311568488276, 0.15415188076650121],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p114",
            "pos": [1.110574875798437, 0.5680624556422995],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p115",
            "pos": [1.110574875798437, 0.37388218594748057],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p116",
            "pos": [0.9973030518097927, 0.8721078779276084],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p117",
            "pos": [1.110574875798437, 0.7605393896380412],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p118",
            "pos": [0.6608942512420142, 0.9836763662171755],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p119",
            "pos": [0.8840312278211484, 0.9836763662171755],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p120",
            "pos": [0.33300212916962235, 0.8797728885734564],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p121",
            "pos": [0.4581973030518083, 0.9836763662171755],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p122",
            "pos": [0.1873669268985081, 0.5867991483321506],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p123",
            "pos": [0.20780695528743642, 0.7758694109297375],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p124",
            "pos": [-0.12093683463449403, 0.6106458481192336],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p125",
            "pos": [0.1234918381831071, 1.0705464868701207],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p126",
            "pos": [-0.08687012065294683, 0.905322924059617],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p127",
            "pos": [0.6643009226401688, 1.2357700496806248],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p128",
            "pos": [0.33385379701916107, 1.2357700496806248],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p129",
            "pos": [1.225550035486159, 1.0679914833215045],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p130",
            "pos": [1.025408090844569, 1.2357700496806248],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p131",
            "pos": [1.4256919801277488, 0.6004258339247694],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p132",
            "pos": [1.4256919801277488, 0.9002129169623847],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p133",
            "pos": [1.297090134847408, 0.22654364797728888],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p134",
            "pos": [1.4256919801277488, 0.3704755145493259],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p135",
            "pos": [0.9232079488999276, 0.03151171043293122],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p136",
            "pos": [1.1684882895670674, 0.08261178140525205],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p137",
            "pos": [0.9232079488999276, 0.0246983676366217],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p138",
            "pos": [1.342228530872958, -0.15585521646557843],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p139",
            "pos": [1.1923349893541504, -0.004258339247693366],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p140",
            "pos": [1.4921220723917659, -0.3074520936834634],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p141",
            "pos": [2.790063875088713, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p142",
            "pos": [2.790063875088713, -0.9836763662171752],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p143",
            "pos": [3.002129169623844, -0.6319375443577004],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p144",
            "pos": [2.876933995741658, -0.7843860894251242],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p145",
            "pos": [3.265294535131296, -0.35599716110716817],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p146",
            "pos": [3.12732434350603, -0.4794889992902768],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p147",
            "pos": [3.5386799148332124, -0.12689850958126314],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p148",
            "pos": [3.4032647267565626, -0.23250532292405957],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p149",
            "pos": [3.7831085876508137, 0.08431511710432926],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p150",
            "pos": [3.6740951029098623, -0.02129169623846683],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p151",
            "pos": [3.9594038325053202, 0.30574875798438605],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p152",
            "pos": [3.8921220723917647, 0.18992193044712558],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p153",
            "pos": [4.026685592618876, 0.5680624556422995],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p154",
            "pos": [4.026685592618876, 0.42157558552164653],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p155",
            "pos": [3.9108587650816156, 0.8746628814762245],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p156",
            "pos": [4.026685592618876, 0.7656493967352733],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p157",
            "pos": [3.5889283179559945, 0.9836763662171755],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p158",
            "pos": [3.795031937544355, 0.9836763662171755],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p159",
            "pos": [3.266146202980835, 0.8772178850248402],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p160",
            "pos": [3.393044712562098, 0.9836763662171755],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p161",
            "pos": [3.117104329311566, 0.5782824698367637],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p162",
            "pos": [3.1392476933995717, 0.7707594038325054],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p163",
            "pos": [2.8036905606813316, 0.6072391767210787],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p164",
            "pos": [3.048119233498933, 1.0654364797728888],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p165",
            "pos": [2.837757274662879, 0.8951029098651528],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p166",
            "pos": [3.5889283179559945, 1.2357700496806248],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p167",
            "pos": [3.258481192334987, 1.2357700496806248],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p168",
            "pos": [4.14677075940383, 1.06458481192335],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p169",
            "pos": [3.9517388218594722, 1.2357700496806248],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p170",
            "pos": [4.3418026969481875, 0.5782824698367637],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p171",
            "pos": [4.3418026969481875, 0.8933995741660754],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p172",
            "pos": [4.277927608232787, 0.30063875088715397],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p173",
            "pos": [4.3418026969481875, 0.4386089425124202],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p174",
            "pos": [4.088005677785661, 0.0246983676366217],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p175",
            "pos": [4.214052519517386, 0.16266855926188795],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p176",
            "pos": [3.6059616749467684, -0.4028388928317955],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p177",
            "pos": [3.9619588360539364, -0.11327182398864433],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p178",
            "pos": [3.294251242015611, -0.691554293825408],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p179",
            "pos": [3.410078069552872, -0.5629524485450673],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p180",
            "pos": [3.12732434350603, -0.9393896380411639],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p181",
            "pos": [3.178424414478351, -0.8201561391057487],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p182",
            "pos": [4.379276082327889, -0.9393896380411639],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p183",
            "pos": [4.379276082327889, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p184",
            "pos": [4.730163236337827, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p185",
            "pos": [4.730163236337827, -0.9836763662171752],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p186",
            "pos": [4.942228530872958, -0.6319375443577004],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p187",
            "pos": [4.817033356990772, -0.7843860894251242],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p188",
            "pos": [5.205393896380411, -0.35599716110716817],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p189",
            "pos": [5.067423704755145, -0.4794889992902768],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p190",
            "pos": [5.478779276082326, -0.12689850958126314],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p191",
            "pos": [5.343364088005677, -0.23250532292405957],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p192",
            "pos": [5.723207948899928, 0.08431511710432926],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p193",
            "pos": [5.6141944641589765, -0.02129169623846683],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p194",
            "pos": [5.899503193754434, 0.30574875798438605],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p195",
            "pos": [5.832221433640878, 0.18992193044712558],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p196",
            "pos": [5.9667849538679905, 0.5680624556422995],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p197",
            "pos": [5.9667849538679905, 0.42157558552164653],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p198",
            "pos": [5.850958126330729, 0.8746628814762245],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p199",
            "pos": [5.9667849538679905, 0.7656493967352733],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p200",
            "pos": [5.529027679205109, 0.9836763662171755],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p201",
            "pos": [5.735131298793469, 0.9836763662171755],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p202",
            "pos": [5.206245564229949, 0.8772178850248402],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p203",
            "pos": [5.333144073811212, 0.9836763662171755],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p204",
            "pos": [5.05720369056068, 0.5782824698367637],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p205",
            "pos": [5.079347054648686, 0.7707594038325054],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p206",
            "pos": [4.743789921930446, 0.6072391767210787],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p207",
            "pos": [4.988218594748047, 1.0654364797728888],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p208",
            "pos": [4.777856635911993, 0.8951029098651528],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p209",
            "pos": [5.529027679205109, 1.2357700496806248],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p210",
            "pos": [5.198580553584101, 1.2357700496806248],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p211",
            "pos": [6.086870120652944, 1.06458481192335],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p212",
            "pos": [5.891838183108586, 1.2357700496806248],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p213",
            "pos": [6.281902058197302, 0.5782824698367637],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p214",
            "pos": [6.281902058197302, 0.8933995741660754],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p215",
            "pos": [6.218026969481901, 0.30063875088715397],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p216",
            "pos": [6.281902058197302, 0.4386089425124202],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p217",
            "pos": [6.0281050390347755, 0.0246983676366217],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p218",
            "pos": [6.1541518807665, 0.16266855926188795],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p219",
            "pos": [5.546061036195883, -0.4028388928317955],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p220",
            "pos": [5.902058197303051, -0.11327182398864433],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p221",
            "pos": [5.234350603264725, -0.691554293825408],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p222",
            "pos": [5.350177430801986, -0.5629524485450673],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p223",
            "pos": [5.067423704755145, -0.9393896380411639],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p224",
            "pos": [5.118523775727465, -0.8201561391057487],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p225",
            "pos": [6.3193754435770035, -0.9393896380411639],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p226",
            "pos": [6.3193754435770035, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p227",
            "pos": [7.859190915542938, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p228",
            "pos": [7.363520227111427, -0.4437189496096522],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p229",
            "pos": [6.864442867281761, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p230",
            "pos": [6.533995741660752, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p231",
            "pos": [7.189779985805536, -0.2529453513129879],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p232",
            "pos": [6.564655784244145, 0.6430092264017033],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p233",
            "pos": [6.90361958836054, 0.6430092264017033],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p234",
            "pos": [7.363520227111427, -0.0740951029098651],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p235",
            "pos": [7.820014194464159, 0.6430092264017033],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p236",
            "pos": [8.162384669978708, 0.6430092264017033],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p237",
            "pos": [7.537260468417317, -0.24953867991483314],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p238",
            "pos": [8.201561391057488, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p239",
            "pos": [8.414478353442156, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p240",
            "pos": [8.414478353442156, -0.9836763662171752],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p241",
            "pos": [8.626543647977288, -0.6319375443577004],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p242",
            "pos": [8.501348474095101, -0.7843860894251242],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p243",
            "pos": [8.88970901348474, -0.35599716110716817],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p244",
            "pos": [8.751738821859474, -0.4794889992902768],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p245",
            "pos": [9.163094393186656, -0.12689850958126314],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p246",
            "pos": [9.027679205110006, -0.23250532292405957],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p247",
            "pos": [9.407523066004257, 0.08431511710432926],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p248",
            "pos": [9.298509581263307, -0.02129169623846683],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p249",
            "pos": [9.583818310858764, 0.30574875798438605],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p250",
            "pos": [9.516536550745208, 0.18992193044712558],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p251",
            "pos": [9.65110007097232, 0.5680624556422995],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p252",
            "pos": [9.65110007097232, 0.42157558552164653],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p253",
            "pos": [9.535273243435059, 0.8746628814762245],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p254",
            "pos": [9.65110007097232, 0.7656493967352733],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p255",
            "pos": [9.213342796309439, 0.9836763662171755],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p256",
            "pos": [9.419446415897799, 0.9836763662171755],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p257",
            "pos": [8.890560681334279, 0.8772178850248402],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p258",
            "pos": [9.017459190915542, 0.9836763662171755],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p259",
            "pos": [8.74151880766501, 0.5782824698367637],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p260",
            "pos": [8.763662171753015, 0.7707594038325054],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p261",
            "pos": [8.428105039034776, 0.6072391767210787],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p262",
            "pos": [8.672533711852376, 1.0654364797728888],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p263",
            "pos": [8.462171753016323, 0.8951029098651528],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p264",
            "pos": [9.213342796309439, 1.2357700496806248],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p265",
            "pos": [8.88289567068843, 1.2357700496806248],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p266",
            "pos": [9.771185237757274, 1.06458481192335],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p267",
            "pos": [9.576153300212916, 1.2357700496806248],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p268",
            "pos": [9.966217175301631, 0.5782824698367637],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p269",
            "pos": [9.966217175301631, 0.8933995741660754],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p270",
            "pos": [9.90234208658623, 0.30063875088715397],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p271",
            "pos": [9.966217175301631, 0.4386089425124202],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p272",
            "pos": [9.712420156139105, 0.0246983676366217],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p273",
            "pos": [9.83846699787083, 0.16266855926188795],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p274",
            "pos": [9.230376153300211, -0.4028388928317955],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p275",
            "pos": [9.58637331440738, -0.11327182398864433],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p276",
            "pos": [8.918665720369056, -0.691554293825408],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p277",
            "pos": [9.034492547906316, -0.5629524485450673],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p278",
            "pos": [8.751738821859474, -0.9393896380411639],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p279",
            "pos": [8.802838892831794, -0.8201561391057487],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p280",
            "pos": [10.003690560681333, -0.9393896380411639],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p281",
            "pos": [10.003690560681333, -1.2],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p282",
            "pos": [11.982966643009227, 0.0008516678495387175],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p283",
            "pos": [11.770901348474096, -0.9172462739531582],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p284",
            "pos": [11.982966643009227, -0.6004258339247693],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p285",
            "pos": [11.144925479063165, -1.234066713981547],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p286",
            "pos": [11.558836053938965, -1.234066713981547],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p287",
            "pos": [10.523207948899929, -0.9189496096522356],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p288",
            "pos": [10.731014904187367, -1.234066713981547],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p289",
            "pos": [10.315400993612492, 0.0008516678495387175],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p290",
            "pos": [10.315400993612492, -0.603832505322924],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p291",
            "pos": [10.517246273953159, 0.9274662881476223],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p292",
            "pos": [10.315400993612492, 0.6191625266146203],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p293",
            "pos": [11.15514549325763, 1.2357700496806248],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p294",
            "pos": [10.719091554293826, 1.2357700496806248],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p295",
            "pos": [11.781121362668559, 0.9240596167494679],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p296",
            "pos": [11.579276082327892, 1.2357700496806248],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p297",
            "pos": [11.982966643009227, 0.6123491838183108],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p298",
            "pos": [11.67125621007807, 0.0008516678495387175],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p299",
            "pos": [11.551171043293117, 0.7537260468417317],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p300",
            "pos": [11.67125621007807, 0.5203690560681336],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p301",
            "pos": [11.15514549325763, 0.9870830376153299],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p302",
            "pos": [11.431085876508162, 0.9870830376153299],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p303",
            "pos": [10.74889992902768, 0.7571327182398866],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p304",
            "pos": [10.872391767210788, 0.9870830376153299],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p305",
            "pos": [10.625408090844571, 0.0008516678495387175],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p306",
            "pos": [10.625408090844571, 0.5271823988644428],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p307",
            "pos": [10.750603264726758, -0.7469127040454222],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p308",
            "pos": [10.625408090844571, -0.5101490418736692],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p309",
            "pos": [11.14833215046132, -0.9836763662171752],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p310",
            "pos": [10.875798438608943, -0.9836763662171752],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p311",
            "pos": [11.545209368346345, -0.7418026969481901],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p312",
            "pos": [11.41916252661462, -0.9836763662171752],
            "fixed": true,
            "link": "j1"
          },
          {
            "id": "p313",
            "pos": [11.67125621007807, -0.4999290276792051],
            "fixed": true,
            "link": "j1"
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l7",
            "type": "line",
            "a": 7,
            "b": 8,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l8",
            "type": "line",
            "a": 8,
            "b": 1,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n1",
            "type": "conic",
            "a": 9,
            "b": 10,
            "apex": 11,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n2",
            "type": "conic",
            "a": 10,
            "b": 12,
            "apex": 13,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l9",
            "type": "line",
            "a": 12,
            "b": 14,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l10",
            "type": "line",
            "a": 14,
            "b": 15,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l11",
            "type": "line",
            "a": 15,
            "b": 16,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l12",
            "type": "line",
            "a": 16,
            "b": 17,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l13",
            "type": "line",
            "a": 17,
            "b": 18,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n3",
            "type": "conic",
            "a": 18,
            "b": 19,
            "apex": 20,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n4",
            "type": "conic",
            "a": 19,
            "b": 9,
            "apex": 21,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n5",
            "type": "conic",
            "a": 22,
            "b": 23,
            "apex": 24,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l14",
            "type": "line",
            "a": 23,
            "b": 25,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l15",
            "type": "line",
            "a": 25,
            "b": 26,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l16",
            "type": "line",
            "a": 26,
            "b": 27,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n6",
            "type": "conic",
            "a": 27,
            "b": 22,
            "apex": 28,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l17",
            "type": "line",
            "a": 29,
            "b": 30,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l18",
            "type": "line",
            "a": 30,
            "b": 31,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l19",
            "type": "line",
            "a": 31,
            "b": 32,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l20",
            "type": "line",
            "a": 32,
            "b": 33,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l21",
            "type": "line",
            "a": 33,
            "b": 34,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l22",
            "type": "line",
            "a": 34,
            "b": 35,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l23",
            "type": "line",
            "a": 35,
            "b": 36,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l24",
            "type": "line",
            "a": 36,
            "b": 37,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l25",
            "type": "line",
            "a": 37,
            "b": 38,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l26",
            "type": "line",
            "a": 38,
            "b": 39,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l27",
            "type": "line",
            "a": 39,
            "b": 40,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l28",
            "type": "line",
            "a": 40,
            "b": 29,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n7",
            "type": "conic",
            "a": 41,
            "b": 42,
            "apex": 43,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n8",
            "type": "conic",
            "a": 42,
            "b": 44,
            "apex": 45,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l29",
            "type": "line",
            "a": 44,
            "b": 46,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l30",
            "type": "line",
            "a": 46,
            "b": 47,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l31",
            "type": "line",
            "a": 47,
            "b": 48,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n9",
            "type": "conic",
            "a": 48,
            "b": 49,
            "apex": 50,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n10",
            "type": "conic",
            "a": 49,
            "b": 51,
            "apex": 52,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n11",
            "type": "conic",
            "a": 51,
            "b": 53,
            "apex": 54,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n12",
            "type": "conic",
            "a": 53,
            "b": 55,
            "apex": 56,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n13",
            "type": "conic",
            "a": 55,
            "b": 41,
            "apex": 57,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n14",
            "type": "conic",
            "a": 58,
            "b": 59,
            "apex": 60,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n15",
            "type": "conic",
            "a": 59,
            "b": 61,
            "apex": 62,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l32",
            "type": "line",
            "a": 61,
            "b": 63,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l33",
            "type": "line",
            "a": 63,
            "b": 64,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l34",
            "type": "line",
            "a": 64,
            "b": 65,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n16",
            "type": "conic",
            "a": 65,
            "b": 66,
            "apex": 67,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n17",
            "type": "conic",
            "a": 66,
            "b": 58,
            "apex": 68,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n18",
            "type": "conic",
            "a": 69,
            "b": 70,
            "apex": 71,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l35",
            "type": "line",
            "a": 70,
            "b": 72,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l36",
            "type": "line",
            "a": 72,
            "b": 73,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l37",
            "type": "line",
            "a": 73,
            "b": 74,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n19",
            "type": "conic",
            "a": 74,
            "b": 75,
            "apex": 76,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n20",
            "type": "conic",
            "a": 75,
            "b": 69,
            "apex": 77,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l38",
            "type": "line",
            "a": 78,
            "b": 79,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l39",
            "type": "line",
            "a": 79,
            "b": 80,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l40",
            "type": "line",
            "a": 80,
            "b": 81,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l41",
            "type": "line",
            "a": 81,
            "b": 82,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n21",
            "type": "conic",
            "a": 82,
            "b": 83,
            "apex": 84,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l42",
            "type": "line",
            "a": 83,
            "b": 85,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l43",
            "type": "line",
            "a": 85,
            "b": 86,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l44",
            "type": "line",
            "a": 86,
            "b": 87,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l45",
            "type": "line",
            "a": 87,
            "b": 88,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l46",
            "type": "line",
            "a": 88,
            "b": 78,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n22",
            "type": "conic",
            "a": 89,
            "b": 90,
            "apex": 91,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n23",
            "type": "conic",
            "a": 90,
            "b": 92,
            "apex": 93,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n24",
            "type": "conic",
            "a": 92,
            "b": 94,
            "apex": 95,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n25",
            "type": "conic",
            "a": 94,
            "b": 96,
            "apex": 97,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l47",
            "type": "line",
            "a": 96,
            "b": 98,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n26",
            "type": "conic",
            "a": 98,
            "b": 99,
            "apex": 100,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n27",
            "type": "conic",
            "a": 99,
            "b": 101,
            "apex": 102,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n28",
            "type": "conic",
            "a": 101,
            "b": 103,
            "apex": 104,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n29",
            "type": "conic",
            "a": 103,
            "b": 105,
            "apex": 106,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n30",
            "type": "conic",
            "a": 105,
            "b": 107,
            "apex": 108,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l48",
            "type": "line",
            "a": 107,
            "b": 109,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l49",
            "type": "line",
            "a": 109,
            "b": 110,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l50",
            "type": "line",
            "a": 110,
            "b": 111,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n31",
            "type": "conic",
            "a": 111,
            "b": 112,
            "apex": 113,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n32",
            "type": "conic",
            "a": 112,
            "b": 114,
            "apex": 115,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n33",
            "type": "conic",
            "a": 114,
            "b": 116,
            "apex": 117,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n34",
            "type": "conic",
            "a": 116,
            "b": 118,
            "apex": 119,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n35",
            "type": "conic",
            "a": 118,
            "b": 120,
            "apex": 121,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n36",
            "type": "conic",
            "a": 120,
            "b": 122,
            "apex": 123,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l51",
            "type": "line",
            "a": 122,
            "b": 124,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n37",
            "type": "conic",
            "a": 124,
            "b": 125,
            "apex": 126,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n38",
            "type": "conic",
            "a": 125,
            "b": 127,
            "apex": 128,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n39",
            "type": "conic",
            "a": 127,
            "b": 129,
            "apex": 130,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n40",
            "type": "conic",
            "a": 129,
            "b": 131,
            "apex": 132,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n41",
            "type": "conic",
            "a": 131,
            "b": 133,
            "apex": 134,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n42",
            "type": "conic",
            "a": 133,
            "b": 135,
            "apex": 136,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l52",
            "type": "line",
            "a": 135,
            "b": 137,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n43",
            "type": "conic",
            "a": 137,
            "b": 138,
            "apex": 139,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n44",
            "type": "conic",
            "a": 138,
            "b": 89,
            "apex": 140,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l53",
            "type": "line",
            "a": 141,
            "b": 142,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n45",
            "type": "conic",
            "a": 142,
            "b": 143,
            "apex": 144,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n46",
            "type": "conic",
            "a": 143,
            "b": 145,
            "apex": 146,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n47",
            "type": "conic",
            "a": 145,
            "b": 147,
            "apex": 148,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n48",
            "type": "conic",
            "a": 147,
            "b": 149,
            "apex": 150,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n49",
            "type": "conic",
            "a": 149,
            "b": 151,
            "apex": 152,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n50",
            "type": "conic",
            "a": 151,
            "b": 153,
            "apex": 154,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n51",
            "type": "conic",
            "a": 153,
            "b": 155,
            "apex": 156,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n52",
            "type": "conic",
            "a": 155,
            "b": 157,
            "apex": 158,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n53",
            "type": "conic",
            "a": 157,
            "b": 159,
            "apex": 160,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n54",
            "type": "conic",
            "a": 159,
            "b": 161,
            "apex": 162,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l54",
            "type": "line",
            "a": 161,
            "b": 163,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n55",
            "type": "conic",
            "a": 163,
            "b": 164,
            "apex": 165,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n56",
            "type": "conic",
            "a": 164,
            "b": 166,
            "apex": 167,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n57",
            "type": "conic",
            "a": 166,
            "b": 168,
            "apex": 169,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n58",
            "type": "conic",
            "a": 168,
            "b": 170,
            "apex": 171,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n59",
            "type": "conic",
            "a": 170,
            "b": 172,
            "apex": 173,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n60",
            "type": "conic",
            "a": 172,
            "b": 174,
            "apex": 175,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n61",
            "type": "conic",
            "a": 174,
            "b": 176,
            "apex": 177,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n62",
            "type": "conic",
            "a": 176,
            "b": 178,
            "apex": 179,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n63",
            "type": "conic",
            "a": 178,
            "b": 180,
            "apex": 181,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l55",
            "type": "line",
            "a": 180,
            "b": 182,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l56",
            "type": "line",
            "a": 182,
            "b": 183,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l57",
            "type": "line",
            "a": 183,
            "b": 141,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l58",
            "type": "line",
            "a": 184,
            "b": 185,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n64",
            "type": "conic",
            "a": 185,
            "b": 186,
            "apex": 187,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n65",
            "type": "conic",
            "a": 186,
            "b": 188,
            "apex": 189,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n66",
            "type": "conic",
            "a": 188,
            "b": 190,
            "apex": 191,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n67",
            "type": "conic",
            "a": 190,
            "b": 192,
            "apex": 193,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n68",
            "type": "conic",
            "a": 192,
            "b": 194,
            "apex": 195,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n69",
            "type": "conic",
            "a": 194,
            "b": 196,
            "apex": 197,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n70",
            "type": "conic",
            "a": 196,
            "b": 198,
            "apex": 199,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n71",
            "type": "conic",
            "a": 198,
            "b": 200,
            "apex": 201,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n72",
            "type": "conic",
            "a": 200,
            "b": 202,
            "apex": 203,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n73",
            "type": "conic",
            "a": 202,
            "b": 204,
            "apex": 205,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l59",
            "type": "line",
            "a": 204,
            "b": 206,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n74",
            "type": "conic",
            "a": 206,
            "b": 207,
            "apex": 208,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n75",
            "type": "conic",
            "a": 207,
            "b": 209,
            "apex": 210,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n76",
            "type": "conic",
            "a": 209,
            "b": 211,
            "apex": 212,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n77",
            "type": "conic",
            "a": 211,
            "b": 213,
            "apex": 214,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n78",
            "type": "conic",
            "a": 213,
            "b": 215,
            "apex": 216,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n79",
            "type": "conic",
            "a": 215,
            "b": 217,
            "apex": 218,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n80",
            "type": "conic",
            "a": 217,
            "b": 219,
            "apex": 220,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n81",
            "type": "conic",
            "a": 219,
            "b": 221,
            "apex": 222,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n82",
            "type": "conic",
            "a": 221,
            "b": 223,
            "apex": 224,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l60",
            "type": "line",
            "a": 223,
            "b": 225,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l61",
            "type": "line",
            "a": 225,
            "b": 226,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l62",
            "type": "line",
            "a": 226,
            "b": 184,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l63",
            "type": "line",
            "a": 227,
            "b": 228,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l64",
            "type": "line",
            "a": 228,
            "b": 229,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l65",
            "type": "line",
            "a": 229,
            "b": 230,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l66",
            "type": "line",
            "a": 230,
            "b": 231,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l67",
            "type": "line",
            "a": 231,
            "b": 232,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l68",
            "type": "line",
            "a": 232,
            "b": 233,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l69",
            "type": "line",
            "a": 233,
            "b": 234,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l70",
            "type": "line",
            "a": 234,
            "b": 235,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l71",
            "type": "line",
            "a": 235,
            "b": 236,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l72",
            "type": "line",
            "a": 236,
            "b": 237,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l73",
            "type": "line",
            "a": 237,
            "b": 238,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l74",
            "type": "line",
            "a": 238,
            "b": 227,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l75",
            "type": "line",
            "a": 239,
            "b": 240,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n83",
            "type": "conic",
            "a": 240,
            "b": 241,
            "apex": 242,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n84",
            "type": "conic",
            "a": 241,
            "b": 243,
            "apex": 244,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n85",
            "type": "conic",
            "a": 243,
            "b": 245,
            "apex": 246,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n86",
            "type": "conic",
            "a": 245,
            "b": 247,
            "apex": 248,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n87",
            "type": "conic",
            "a": 247,
            "b": 249,
            "apex": 250,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n88",
            "type": "conic",
            "a": 249,
            "b": 251,
            "apex": 252,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n89",
            "type": "conic",
            "a": 251,
            "b": 253,
            "apex": 254,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n90",
            "type": "conic",
            "a": 253,
            "b": 255,
            "apex": 256,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n91",
            "type": "conic",
            "a": 255,
            "b": 257,
            "apex": 258,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n92",
            "type": "conic",
            "a": 257,
            "b": 259,
            "apex": 260,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l76",
            "type": "line",
            "a": 259,
            "b": 261,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n93",
            "type": "conic",
            "a": 261,
            "b": 262,
            "apex": 263,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n94",
            "type": "conic",
            "a": 262,
            "b": 264,
            "apex": 265,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n95",
            "type": "conic",
            "a": 264,
            "b": 266,
            "apex": 267,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n96",
            "type": "conic",
            "a": 266,
            "b": 268,
            "apex": 269,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n97",
            "type": "conic",
            "a": 268,
            "b": 270,
            "apex": 271,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n98",
            "type": "conic",
            "a": 270,
            "b": 272,
            "apex": 273,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n99",
            "type": "conic",
            "a": 272,
            "b": 274,
            "apex": 275,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n100",
            "type": "conic",
            "a": 274,
            "b": 276,
            "apex": 277,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n101",
            "type": "conic",
            "a": 276,
            "b": 278,
            "apex": 279,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l77",
            "type": "line",
            "a": 278,
            "b": 280,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l78",
            "type": "line",
            "a": 280,
            "b": 281,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "l79",
            "type": "line",
            "a": 281,
            "b": 239,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n102",
            "type": "conic",
            "a": 282,
            "b": 283,
            "apex": 284,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n103",
            "type": "conic",
            "a": 283,
            "b": 285,
            "apex": 286,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n104",
            "type": "conic",
            "a": 285,
            "b": 287,
            "apex": 288,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n105",
            "type": "conic",
            "a": 287,
            "b": 289,
            "apex": 290,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n106",
            "type": "conic",
            "a": 289,
            "b": 291,
            "apex": 292,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n107",
            "type": "conic",
            "a": 291,
            "b": 293,
            "apex": 294,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n108",
            "type": "conic",
            "a": 293,
            "b": 295,
            "apex": 296,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n109",
            "type": "conic",
            "a": 295,
            "b": 282,
            "apex": 297,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n110",
            "type": "conic",
            "a": 298,
            "b": 299,
            "apex": 300,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n111",
            "type": "conic",
            "a": 299,
            "b": 301,
            "apex": 302,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n112",
            "type": "conic",
            "a": 301,
            "b": 303,
            "apex": 304,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n113",
            "type": "conic",
            "a": 303,
            "b": 305,
            "apex": 306,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n114",
            "type": "conic",
            "a": 305,
            "b": 307,
            "apex": 308,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n115",
            "type": "conic",
            "a": 307,
            "b": 309,
            "apex": 310,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n116",
            "type": "conic",
            "a": 309,
            "b": 311,
            "apex": 312,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          },
          {
            "id": "n117",
            "type": "conic",
            "a": 311,
            "b": 298,
            "apex": 313,
            "rho": 0.5,
            "construction": false,
            "link": "j1"
          }
        ],
        "constraints": [],
        "links": [
          {
            "id": "j1",
            "kind": "text",
            "source": {
              "type": "text",
              "text": "TPKB v3 22x20",
              "at": [0.0, 0.0],
              "height": 2.4,
              "angle": 0.0,
              "style": {
                "align": "center",
                "vertical_align": "middle"
              },
              "exprs": {
                "text": "'TPKB v3 ' + number(tube_od) + 'x' + number(tube_id)"
              }
            }
          }
        ],
        "counters": {
          "j": 1,
          "l": 79,
          "n": 117,
          "p": 313
        }
      }
    },
    {
      "id": 101,
      "name": "Extrude6",
      "suppressed": false,
      "param_names": [
        "d29"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 100,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "0.45",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "join",
      "targets": [
        "StealthBarEndCore"
      ]
    },
    {
      "id": 102,
      "name": "ChanTop",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XY"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          }
        ],
        "curves": [],
        "constraints": [],
        "wires": [
          {
            "id": "w9",
            "pts": [
              [35.0, 3.4545, 0.0],
              [34.87535835008105, 3.494996005188045, 0.0],
              [34.75137107857096, 3.5352792807194757, 0.0],
              [34.627944702839905, 3.575380216545237, 0.0],
              [34.504985740258036, 3.615329202616274, 0.0],
              [34.38240070819552, 3.6551566288835318, 0.0],
              [34.26009612402252, 3.6948928852979543, 0.0],
              [34.137978505109196, 3.734568361810487, 0.0],
              [34.0159543688257, 3.774213448372076, 0.0],
              [33.893930232542225, 3.813858534933665, 0.0],
              [33.771812613628896, 3.8535340114461976, 0.0],
              [33.649508029455895, 3.893270267860621, 0.0],
              [33.526922997393385, 3.933097694127879, 0.0],
              [33.403964034811516, 3.973046680198915, 0.0],
              [33.28053765908046, 4.013147616024677, 0.0],
              [33.15655038757038, 4.053430891556108, 0.0],
              [33.03190873765142, 4.093926896744152, 0.0],
              [32.90651922669376, 4.134666021539757, 0.0],
              [32.78028837206756, 4.175678655893863, 0.0],
              [32.65312269114297, 4.2169951897574185, 0.0],
              [32.52492870129017, 4.2586460130813695, 0.0],
              [32.39561291987931, 4.300661515816657, 0.0],
              [32.26508186428055, 4.343072087914229, 0.0],
              [32.13324205186406, 4.385908119325027, 0.0],
              [32.0, 4.4292, 0.0],
              [31.84285633404956, 4.480324951459237, 0.0],
              [31.681165077180943, 4.5330498534247825, 0.0],
              [31.515433434471337, 4.5871924503755075, 0.0],
              [31.346168610997946, 4.642570486790286, 0.0],
              [31.173877811837936, 4.699001707147989, 0.0],
              [30.999068242068507, 4.756303855927488, 0.0],
              [30.82224710676684, 4.8142946776076565, 0.0],
              [30.643921611010125, 4.872791916667365, 0.0],
              [30.464598959875538, 4.931613317585488, 0.0],
              [30.284786358440286, 4.990576624840896, 0.0],
              [30.104991011781536, 5.049499582912463, 0.0],
              [29.92572012497648, 5.1081999362790595, 0.0],
              [29.74748090310231, 5.166495429419557, 0.0],
              [29.570780551236208, 5.224203806812829, 0.0],
              [29.396126274455355, 5.2811428129377465, 0.0],
              [29.224025277836954, 5.337130192273183, 0.0],
              [29.054984766458176, 5.39198368929801, 0.0],
              [28.88951194539621, 5.4455210484911, 0.0],
              [28.728114019728253, 5.4975600143313255, 0.0],
              [28.57129819453148, 5.5479183312975575, 0.0],
              [28.41957167488309, 5.59641374386867, 0.0],
              [28.27344166586025, 5.642863996523534, 0.0],
              [28.13341537254016, 5.687086833741019, 0.0],
              [28.000000000000004, 5.728900000000001, 0.0],
              [27.91869716950282, 5.754264964721934, 0.0],
              [27.83972380825826, 5.778887085165603, 0.0],
              [27.76292346093935, 5.802807154743785, 0.0],
              [27.688139672219123, 5.826065966869271, 0.0],
              [27.615215986770593, 5.8487043149548406, 0.0],
              [27.543995949266808, 5.87076299241328, 0.0],
              [27.47432310438078, 5.892282792657372, 0.0],
              [27.40604099678553, 5.913304509099903, 0.0],
              [27.338993171154115, 5.933868935153658, 0.0],
              [27.27302317215954, 5.954016864231418, 0.0],
              [27.207974544474844, 5.973789089745971, 0.0],
              [27.143690832773046, 5.993226405110098, 0.0],
              [27.080015581727174, 6.012369603736586, 0.0],
              [27.01679233601027, 6.031259479038216, 0.0],
              [26.95386464029534, 6.0499368244277765, 0.0],
              [26.891076039255427, 6.068442433318048, 0.0],
              [26.82827007756356, 6.0868170991218165, 0.0],
              [26.765290299892758, 6.105101615251868, 0.0],
              [26.70198025091606, 6.123336775120984, 0.0],
              [26.638183475306487, 6.141563372141951, 0.0],
              [26.573743517737064, 6.159822199727551, 0.0],
              [26.508503922880823, 6.17815405129057, 0.0],
              [26.442308235410795, 6.196599720243792, 0.0],
              [26.375, 6.2152, 0.0],
              [26.307486979079908, 6.233706855567328, 0.0],
              [26.239953324767246, 6.252073984053671, 0.0],
              [26.172399534748976, 6.270302867742003, 0.0],
              [26.104826106712064, 6.288394988915292, 0.0],
              [26.037233538343497, 6.306351829856516, 0.0],
              [25.969622327330242, 6.324174872848645, 0.0],
              [25.901992971359274, 6.341865600174648, 0.0],
              [25.834345968117567, 6.359425494117503, 0.0],
              [25.766681815292095, 6.376856036960179, 0.0],
              [25.69900101056982, 6.394158710985648, 0.0],
              [25.631304051637734, 6.411334998476883, 0.0],
              [25.563591436182804, 6.428386381716855, 0.0],
              [25.495863661892002, 6.445314342988539, 0.0],
              [25.4281212264523, 6.462120364574904, 0.0],
              [25.360364627550666, 6.478805928758925, 0.0],
              [25.29259436287409, 6.495372517823574, 0.0],
              [25.22481093010953, 6.511821614051821, 0.0],
              [25.157014826943964, 6.528154699726639, 0.0],
              [25.08920655106437, 6.544373257131002, 0.0],
              [25.02138660015772, 6.560478768547879, 0.0],
              [24.95355547191098, 6.576472716260247, 0.0],
              [24.88571366401113, 6.5923565825510755, 0.0],
              [24.81786167414515, 6.6081318497033354, 0.0],
              [24.750000000000004, 6.623800000000001, 0.0],
              [24.68244008371209, 6.639278345407652, 0.0],
              [24.61486417129846, 6.654629038208396, 0.0],
              [24.54727268416306, 6.6698536850374746, 0.0],
              [24.479666043709855, 6.684953892530124, 0.0],
              [24.41204467134279, 6.699931267321582, 0.0],
              [24.344408988465833, 6.714787416047087, 0.0],
              [24.276759416482935, 6.729523945341876, 0.0],
              [24.20909637679806, 6.744142461841191, 0.0],
              [24.14142029081517, 6.75864457218027, 0.0],
              [24.073731579938205, 6.773031882994347, 0.0],
              [24.00603066557113, 6.787306000918665, 0.0],
              [23.938317969117918, 6.80146853258846, 0.0],
              [23.8705939119825, 6.815521084638972, 0.0],
              [23.802858915568848, 6.829465263705435, 0.0],
              [23.73511340128092, 6.843302676423093, 0.0],
              [23.667357790522665, 6.857034929427181, 0.0],
              [23.59959250469806, 6.87066362935294, 0.0],
              [23.531817965211037, 6.884190382835605, 0.0],
              [23.464034593465577, 6.897616796510416, 0.0],
              [23.396242810865605, 6.9109444770126105, 0.0],
              [23.32844303881512, 6.924175030977429, 0.0],
              [23.260635698718044, 6.937310065040108, 0.0],
              [23.192821211978355, 6.950351185835887, 0.0],
              [23.125, 6.9633, 0.0],
              [23.057400851123845, 6.976101151728534, 0.0],
              [22.989789681081938, 6.9887874103387215, 0.0],
              [22.92216683444681, 7.001360496610794, 0.0],
              [22.854532655790962, 7.013822131324976, 0.0],
              [22.786887489686915, 7.026174035261491, 0.0],
              [22.719231680707196, 7.03841792920057, 0.0],
              [22.651565573424307, 7.050555533922436, 0.0],
              [22.583889512410774, 7.062588570207316, 0.0],
              [22.516203842239108, 7.0745187588354375, 0.0],
              [22.44850890748183, 7.086347820587024, 0.0],
              [22.38080505271146, 7.098077476242305, 0.0],
              [22.31309262250051, 7.109709446581505, 0.0],
              [22.245371961421494, 7.121245452384852, 0.0],
              [22.177643414046933, 7.1326872144325675, 0.0],
              [22.10990732494934, 7.144036453504886, 0.0],
              [22.042164038701237, 7.1552948903820255, 0.0],
              [21.974413899875145, 7.16646424584422, 0.0],
              [21.906657253043566, 7.177546240671688, 0.0],
              [21.838894442779033, 7.1885425956446625, 0.0],
              [21.77112581365405, 7.199455031543366, 0.0],
              [21.70335171024114, 7.210285269148024, 0.0],
              [21.635572477112817, 7.221035029238864, 0.0],
              [21.567788458841594, 7.231706032596114, 0.0],
              [21.5, 7.2423, 0.0],
              [21.432369058980658, 7.252779302407706, 0.0],
              [21.36472941516968, 7.26315744916058, 0.0],
              [21.29708133761595, 7.2734362266731205, 0.0],
              [21.229425095368367, 7.283617421359828, 0.0],
              [21.16176095747582, 7.293702819635206, 0.0],
              [21.09408919298719, 7.30369420791375, 0.0],
              [21.026410070951393, 7.313593372609968, 0.0],
              [20.958723860417294, 7.3234021001383525, 0.0],
              [20.89103083043381, 7.333122176913408, 0.0],
              [20.823331250049808, 7.342755389349632, 0.0],
              [20.7556253883142, 7.352303523861531, 0.0],
              [20.68791351427586, 7.3617683668636, 0.0],
              [20.620195896983695, 7.371151704770341, 0.0],
              [20.552472805486588, 7.380455323996254, 0.0],
              [20.48474450883343, 7.389681010955842, 0.0],
              [20.417011276073122, 7.398830552063602, 0.0],
              [20.349273376254544, 7.4079057337340375, 0.0],
              [20.281531078426596, 7.416908342381646, 0.0],
              [20.21378465163817, 7.425840164420934, 0.0],
              [20.146034364938146, 7.434702986266393, 0.0],
              [20.078280487375427, 7.44349859433253, 0.0],
              [20.0105232879989, 7.452228775033841, 0.0],
              [19.942763035857464, 7.460895314784834, 0.0],
              [19.875000000000004, 7.469500000000001, 0.0],
              [19.807344395185837, 7.478016298059374, 0.0],
              [19.739682740540832, 7.486445975300786, 0.0],
              [19.672015235802576, 7.494790818380528, 0.0],
              [19.604342080708637, 7.503052613954889, 0.0],
              [19.536663474996587, 7.511233148680165, 0.0],
              [19.468979618403996, 7.51933420921264, 0.0],
              [19.401290710668448, 7.527357582208607, 0.0],
              [19.33359695152751, 7.5353050543243585, 0.0],
              [19.265898540718755, 7.5431784122161805, 0.0],
              [19.19819567797976, 7.5509794425403705, 0.0],
              [19.1304885630481, 7.558709931953214, 0.0],
              [19.06277739566135, 7.566371667111003, 0.0],
              [18.995062375557083, 7.5739664346700275, 0.0],
              [18.92734370247286, 7.581496021286579, 0.0],
              [18.859621576146274, 7.588962213616949, 0.0],
              [18.791896196314887, 7.596366798317424, 0.0],
              [18.724167762716284, 7.603711562044301, 0.0],
              [18.65643647508803, 7.610998291453866, 0.0],
              [18.588702533167698, 7.61822877320241, 0.0],
              [18.520966136692863, 7.625404793946224, 0.0],
              [18.453227485401108, 7.6325281403416, 0.0],
              [18.38548677902999, 7.639600599044827, 0.0],
              [18.3177442173171, 7.646623956712197, 0.0],
              [18.25, 7.653600000000001, 0.0],
              [18.182326151624746, 7.6605085871390655, 0.0],
              [18.114648238031865, 7.667344636690685, 0.0],
              [18.04696640465666, 7.6741099837748195, 0.0],
              [17.979280796934454, 7.680806463511422, 0.0],
              [17.91159156030056, 7.687435911020461, 0.0],
              [17.84389884019028, 7.6940001614218865, 0.0],
              [17.776202782038933, 7.700501049835663, 0.0],
              [17.708503531281828, 7.706940411381748, 0.0],
              [17.64080123335428, 7.713320081180102, 0.0],
              [17.5730960336916, 7.7196418943506835, 0.0],
              [17.505388077729094, 7.7259076860134535, 0.0],
              [17.43767751090209, 7.73211929128837, 0.0],
              [17.369964478645883, 7.738278545295392, 0.0],
              [17.3022491263958, 7.744387283154481, 0.0],
              [17.234531599587136, 7.750447339985592, 0.0],
              [17.166812043655217, 7.756460550908688, 0.0],
              [17.099090604035354, 7.7624287510437275, 0.0],
              [17.031367426162852, 7.768353775510669, 0.0],
              [16.96364265547303, 7.774237459429473, 0.0],
              [16.895916437401194, 7.780081637920098, 0.0],
              [16.828188917382665, 7.785888146102504, 0.0],
              [16.760460240852748, 7.791658819096651, 0.0],
              [16.692730553246758, 7.797395492022497, 0.0],
              [16.625, 7.803099999999999, 0.0],
              [16.55731303472506, 7.808759660762113, 0.0],
              [16.489623703514265, 7.814368698342113, 0.0],
              [16.421932075619054, 7.819927923085836, 0.0],
              [16.354238220290853, 7.825438145339122, 0.0],
              [16.28654220678109, 7.830900175447805, 0.0],
              [16.218844104341198, 7.83631482375772, 0.0],
              [16.151143982222607, 7.841682900614704, 0.0],
              [16.083441909676733, 7.84700521636459, 0.0],
              [16.01573795595502, 7.852282581353219, 0.0],
              [15.9480321903089, 7.8575158059264245, 0.0],
              [15.880324681989784, 7.862705700430039, 0.0],
              [15.81261550024912, 7.867853075209907, 0.0],
              [15.744904714338324, 7.872958740611855, 0.0],
              [15.677192393508836, 7.878023506981728, 0.0],
              [15.609478607012074, 7.883048184665356, 0.0],
              [15.541763424099475, 7.888033584008577, 0.0],
              [15.47404691402247, 7.892980515357227, 0.0],
              [15.406329146032478, 7.897889789057139, 0.0],
              [15.338610189380935, 7.902762215454154, 0.0],
              [15.270890113319279, 7.9075986048941065, 0.0],
              [15.203168987098925, 7.91239976772283, 0.0],
              [15.135446879971308, 7.917166514286163, 0.0],
              [15.067723861187858, 7.921899654929942, 0.0],
              [15.0, 7.9266, 0.0],
              [14.932306788503121, 7.931262747529133, 0.0],
              [14.864612020622515, 7.935886968421953, 0.0],
              [14.796915729282007, 7.940472676221406, 0.0],
              [14.729217947405436, 7.945019884470438, 0.0],
              [14.661518707916633, 7.949528606711998, 0.0],
              [14.593818043739423, 7.953998856489025, 0.0],
              [14.526115987797635, 7.958430647344473, 0.0],
              [14.458412573015114, 7.962823992821287, 0.0],
              [14.390707832315679, 7.96717890646241, 0.0],
              [14.323001798623164, 7.971495401810788, 0.0],
              [14.255294504861403, 7.975773492409374, 0.0],
              [14.187585983954218, 7.980013191801104, 0.0],
              [14.119876268825454, 7.984214513528935, 0.0],
              [14.052165392398928, 7.988377471135804, 0.0],
              [13.984453387598482, 7.992502078164663, 0.0],
              [13.916740287347942, 7.996588348158455, 0.0],
              [13.849026124571141, 8.00063629466013, 0.0],
              [13.781310932191907, 8.004645931212634, 0.0],
              [13.713594743134076, 8.008617271358908, 0.0],
              [13.645877590321474, 8.012550328641902, 0.0],
              [13.578159506677935, 8.016445116604558, 0.0],
              [13.510440525127288, 8.020301648789834, 0.0],
              [13.442720678593364, 8.024119938740665, 0.0],
              [13.375, 8.027899999999999, 0.0],
              [13.307303718437975, 8.031638499590787, 0.0],
              [13.239606086474957, 8.035335255337378, 0.0],
              [13.171907145350167, 8.03899075998227, 0.0],
              [13.104206936302806, 8.042605506267963, 0.0],
              [13.036505500572083, 8.046179986936954, 0.0],
              [12.968802879397218, 8.049714694731747, 0.0],
              [12.901099114017413, 8.053210122394841, 0.0],
              [12.833394245671876, 8.056666762668737, 0.0],
              [12.765688315599828, 8.060085108295935, 0.0],
              [12.697981365040473, 8.063465652018934, 0.0],
              [12.630273435233018, 8.066808886580233, 0.0],
              [12.562564567416679, 8.070115304722332, 0.0],
              [12.494854802830663, 8.073385399187735, 0.0],
              [12.42714418271418, 8.076619662718933, 0.0],
              [12.359432748306443, 8.079818588058439, 0.0],
              [12.291720540846658, 8.08298266794874, 0.0],
              [12.224007601574042, 8.086112395132345, 0.0],
              [12.156293971727798, 8.089208262351754, 0.0],
              [12.088579692547144, 8.09227076234946, 0.0],
              [12.02086480527128, 8.095300387867967, 0.0],
              [11.953149351139425, 8.098297631649771, 0.0],
              [11.885433371390787, 8.101262986437382, 0.0],
              [11.817716907264577, 8.10419694497329, 0.0],
              [11.75, 8.107100000000003, 0.0],
              [11.682299958632353, 8.109968285285122, 0.0],
              [11.614598967580985, 8.112799376036213, 0.0],
              [11.546897058024523, 8.115593680773308, 0.0],
              [11.479194261141583, 8.118351608016445, 0.0],
              [11.41149060811079, 8.121073566285654, 0.0],
              [11.343786130110768, 8.123759964100971, 0.0],
              [11.276080858320134, 8.126411209982427, 0.0],
              [11.20837482391751, 8.129027712450064, 0.0],
              [11.140668058081515, 8.131609880023905, 0.0],
              [11.072960591990778, 8.134158121223994, 0.0],
              [11.005252456823913, 8.13667284457036, 0.0],
              [10.937543683759543, 8.13915445858304, 0.0],
              [10.869834303976294, 8.141603371782063, 0.0],
              [10.802124348652779, 8.14401999268747, 0.0],
              [10.73441384896763, 8.14640472981929, 0.0],
              [10.666702836099459, 8.14875799169756, 0.0],
              [10.598991341226892, 8.151080186842316, 0.0],
              [10.53127939552855, 8.153371723773587, 0.0],
              [10.463567030183052, 8.15563301101141, 0.0],
              [10.39585427636902, 8.157864457075819, 0.0],
              [10.328141165265077, 8.160066470486848, 0.0],
              [10.260427728049846, 8.162239459764532, 0.0],
              [10.192713995901947, 8.164383833428904, 0.0],
              [10.125, 8.1665, 0.0],
              [10.057297110796467, 8.168584323744405, 0.0],
              [9.989593562572846, 8.170633960522668, 0.0],
              [9.92188938064061, 8.17264942902688, 0.0],
              [9.854184590311242, 8.17463124794913, 0.0],
              [9.786479216896211, 8.17657993598151, 0.0],
              [9.718773285707002, 8.178496011816105, 0.0],
              [9.651066822055085, 8.180379994145007, 0.0],
              [9.583359851251945, 8.182232401660304, 0.0],
              [9.515652398609053, 8.184053753054089, 0.0],
              [9.447944489437887, 8.185844567018446, 0.0],
              [9.380236149049924, 8.18760536224547, 0.0],
              [9.312527402756642, 8.189336657427248, 0.0],
              [9.244818275869516, 8.191038971255871, 0.0],
              [9.177108793700025, 8.192712822423424, 0.0],
              [9.10939898155965, 8.194358729622005, 0.0],
              [9.041688864759863, 8.195977211543692, 0.0],
              [8.97397846861214, 8.197568786880584, 0.0],
              [8.90626781842796, 8.199133974324768, 0.0],
              [8.8385569395188, 8.200673292568332, 0.0],
              [8.770845857196138, 8.202187260303367, 0.0],
              [8.703134596771449, 8.203676396221962, 0.0],
              [8.635423183556211, 8.205141219016205, 0.0],
              [8.567711642861905, 8.20658224737819, 0.0],
              [8.5, 8.208, 0.0],
              [8.43229481153454, 8.209391121034413, 0.0],
              [8.364589221433548, 8.210752461512875, 0.0],
              [8.296883247174588, 8.212084432763767, 0.0],
              [8.229176906235216, 8.213387446115446, 0.0],
              [8.16147021609299, 8.21466191289628, 0.0],
              [8.093763194225467, 8.215908244434644, 0.0],
              [8.026055858110205, 8.217126852058891, 0.0],
              [7.958348225224759, 8.2183181470974, 0.0],
              [7.890640313046689, 8.219482540878529, 0.0],
              [7.822932139053556, 8.220620444730656, 0.0],
              [7.755223720722912, 8.22173226998214, 0.0],
              [7.687515075532316, 8.222818427961345, 0.0],
              [7.619806220959327, 8.223879329996647, 0.0],
              [7.552097174481505, 8.224915387416406, 0.0],
              [7.4843879535764035, 8.225927011548992, 0.0],
              [7.416678575721582, 8.226914613722771, 0.0],
              [7.348969058394598, 8.227878605266111, 0.0],
              [7.2812594190730096, 8.228819397507378, 0.0],
              [7.21354967523437, 8.229737401774937, 0.0],
              [7.145839844356244, 8.230633029397161, 0.0],
              [7.078129943916188, 8.23150669170241, 0.0],
              [7.010419991391755, 8.232358800019053, 0.0],
              [6.9427100042605066, 8.233189765675462, 0.0],
              [6.874999999999999, 8.233999999999998, 0.0],
              [6.807293223137606, 8.234786250136978, 0.0],
              [6.739586220442273, 8.23554540061707, 0.0],
              [6.671879004253226, 8.2362779502061, 0.0],
              [6.604171586909688, 8.236984397669875, 0.0],
              [6.536463980750881, 8.237665241774218, 0.0],
              [6.468756198116031, 8.238320981284945, 0.0],
              [6.401048251344361, 8.238952114967873, 0.0],
              [6.333340152775092, 8.239559141588812, 0.0],
              [6.26563191474745, 8.240142559913584, 0.0],
              [6.197923549600658, 8.240702868708002, 0.0],
              [6.130215069673938, 8.241240566737888, 0.0],
              [6.062506487306516, 8.24175615276905, 0.0],
              [5.994797814837616, 8.242250125567312, 0.0],
              [5.927089064606458, 8.242722983898481, 0.0],
              [5.859380248952269, 8.243175226528386, 0.0],
              [5.791671380214271, 8.243607352222831, 0.0],
              [5.7239624707316885, 8.24401985974764, 0.0],
              [5.656253532843744, 8.244413247868627, 0.0],
              [5.58854457888966, 8.244788015351611, 0.0],
              [5.520835621208664, 8.245144660962403, 0.0],
              [5.453126672139975, 8.24548368346682, 0.0],
              [5.385417744022819, 8.24580558163068, 0.0],
              [5.3177088491964195, 8.246110854219804, 0.0],
              [5.25, 8.246399999999998, 0.0],
              [5.182292107451057, 8.246669688958335, 0.0],
              [5.114584123457758, 8.246916570487883, 0.0],
              [5.0468760552630965, 8.24714110027805, 0.0],
              [4.979167910110062, 8.24734373401823, 0.0],
              [4.911459695241651, 8.247524927397826, 0.0],
              [4.843751417900852, 8.247685136106233, 0.0],
              [4.7760430853306595, 8.247824815832853, 0.0],
              [4.708334704774067, 8.247944422267087, 0.0],
              [4.6406262834740675, 8.24804441109833, 0.0],
              [4.57291782867365, 8.248125238015987, 0.0],
              [4.5052093476158115, 8.248187358709455, 0.0],
              [4.43750084754354, 8.248231228868132, 0.0],
              [4.369792335699831, 8.248257304181417, 0.0],
              [4.302083819327677, 8.24826604033871, 0.0],
              [4.234375305670071, 8.248257893029413, 0.0],
              [4.166666801970003, 8.248233317942923, 0.0],
              [4.098958315470468, 8.248192770768641, 0.0],
              [4.031249853414458, 8.248136707195965, 0.0],
              [3.9635414230449655, 8.248065582914295, 0.0],
              [3.8958330316049827, 8.247979853613026, 0.0],
              [3.828124686337502, 8.247879974981565, 0.0],
              [3.760416394485516, 8.247766402709308, 0.0],
              [3.6927081632920173, 8.247639592485651, 0.0],
              [3.625, 8.2475, 0.0],
              [3.5572914559295237, 8.24734443401441, 0.0],
              [3.489582905451023, 8.247169705143234, 0.0],
              [3.421874351937178, 8.2469762691869, 0.0],
              [3.3541657987606714, 8.246764581945847, 0.0],
              [3.286457249294182, 8.246535099220502, 0.0],
              [3.218748706910393, 8.246288276811306, 0.0],
              [3.1510401749819827, 8.246024570518683, 0.0],
              [3.083331656881633, 8.245744436143072, 0.0],
              [3.015623155982027, 8.245448329484907, 0.0],
              [2.9479146756558423, 8.245136706344613, 0.0],
              [2.8802062192757614, 8.244810022522632, 0.0],
              [2.8124977902144668, 8.244468733819389, 0.0],
              [2.744789391844637, 8.244113296035326, 0.0],
              [2.6770810275389536, 8.243744164970867, 0.0],
              [2.609372700670099, 8.243361796426452, 0.0],
              [2.5416644146107514, 8.24296664620251, 0.0],
              [2.473956172733594, 8.242559170099476, 0.0],
              [2.406247978411307, 8.242139823917778, 0.0],
              [2.3385398350165723, 8.24170906345786, 0.0],
              [2.2708317459220693, 8.241267344520141, 0.0],
              [2.203123714500479, 8.240815122905067, 0.0],
              [2.1354157441244843, 8.24035285441306, 0.0],
              [2.067707838166764, 8.239880994844562, 0.0],
              [2.0, 8.2394, 0.0],
              [1.93229115759275, 8.238906588317825, 0.0],
              [1.8645823576108764, 8.238397507903946, 0.0],
              [1.7968736003055512, 8.237873236253588, 0.0],
              [1.729164885927944, 8.23733425086196, 0.0],
              [1.6614562147292267, 8.23678102922429, 0.0],
              [1.5937475869605693, 8.236214048835791, 0.0],
              [1.5260390028731439, 8.23563378719168, 0.0],
              [1.4583304627181213, 8.235040721787183, 0.0],
              [1.3906219667466717, 8.234435330117508, 0.0],
              [1.3229135152099665, 8.233818089677879, 0.0],
              [1.2552051083591766, 8.233189477963512, 0.0],
              [1.1874967464454735, 8.232549972469627, 0.0],
              [1.1197884297200278, 8.231900050691443, 0.0],
              [1.0520801584340096, 8.231240190124176, 0.0],
              [0.9843719328385916, 8.230570868263044, 0.0],
              [0.9166637531849429, 8.229892562603267, 0.0],
              [0.8489556197242358, 8.229205750640062, 0.0],
              [0.7812475327076411, 8.22851090986865, 0.0],
              [0.713539492386329, 8.227808517784247, 0.0],
              [0.6458314990114711, 8.22709905188207, 0.0],
              [0.578123552834239, 8.226382989657337, 0.0],
              [0.5104156541058017, 8.225660808605271, 0.0],
              [0.4427078030773316, 8.224932986221084, 0.0],
              [0.375, 8.2242, 0.0],
              [0.30729114215907416, 8.223458578674421, 0.0],
              [0.23958234279966095, 8.22270546055913, 0.0],
              [0.17187360016646624, 8.221941101398082, 0.0],
              [0.10416491250419638, 8.221165956935238, 0.0],
              [0.03645627805755683, 8.22038048291456, 0.0],
              [-0.03125230492874667, 8.219585135080006, 0.0],
              [-0.09896083821000776, 8.218780369175537, 0.0],
              [-0.16666932354152103, 8.217966640945113, 0.0],
              [-0.2343777626785805, 8.217144406132697, 0.0],
              [-0.3020861573764799, 8.216314120482247, 0.0],
              [-0.3697945093905137, 8.21547623973772, 0.0],
              [-0.4375028204759759, 8.214631219643078, 0.0],
              [-0.5052110923881606, 8.213779515942285, 0.0],
              [-0.5729193268823618, 8.212921584379295, 0.0],
              [-0.6406275257138745, 8.212057880698074, 0.0],
              [-0.7083356906379915, 8.21118886064258, 0.0],
              [-0.7760438234100077, 8.210314979956774, 0.0],
              [-0.8437519257852174, 8.209436694384612, 0.0],
              [-0.9114599995189141, 8.208554459670058, 0.0],
              [-0.9791680463663919, 8.20766873155707, 0.0],
              [-1.046876068082945, 8.206779965789611, 0.0],
              [-1.1145840664238686, 8.20588861811164, 0.0],
              [-1.1822920431444546, 8.204995144267116, 0.0],
              [-1.25, 8.2041, 0.0],
              [-1.317708691246655, 8.20319990183071, 0.0],
              [-1.3854173287118132, 8.202291601134903, 0.0],
              [-1.453125915485284, 8.201375575310497, 0.0],
              [-1.5208344546568764, 8.200452301755409, 0.0],
              [-1.5885429493163992, 8.199522257867551, 0.0],
              [-1.6562514025536608, 8.198585921044844, 0.0],
              [-1.723959817458471, 8.197643768685197, 0.0],
              [-1.791668197120638, 8.196696278186531, 0.0],
              [-1.859376544629972, 8.195743926946758, 0.0],
              [-1.9270848630762805, 8.194787192363794, 0.0],
              [-1.994793155549373, 8.193826551835556, 0.0],
              [-2.062501425139059, 8.19286248275996, 0.0],
              [-2.130209674935146, 8.191895462534918, 0.0],
              [-2.197917908027445, 8.190925968558348, 0.0],
              [-2.265626127505764, 8.189954478228167, 0.0],
              [-2.3333343364599113, 8.188981468942284, 0.0],
              [-2.401042537979696, 8.188007418098623, 0.0],
              [-2.4687507351549276, 8.187032803095097, 0.0],
              [-2.5364589310754146, 8.186058101329616, 0.0],
              [-2.604167128830967, 8.185083790200103, 0.0],
              [-2.6718753315113926, 8.184110347104468, 0.0],
              [-2.7395835422065007, 8.18313824944063, 0.0],
              [-2.8072917640061, 8.182167974606502, 0.0],
              [-2.875, 8.1812, 0.0],
              [-2.94270840653348, 8.180231064512894, 0.0],
              [-3.0104167831799633, 8.179257897657365, 0.0],
              [-3.0781251331469632, 8.178280955119867, 0.0],
              [-3.1458334596419912, 8.177300692586842, 0.0],
              [-3.2135417658725647, 8.176317565744746, 0.0],
              [-3.281250055046196, 8.175332030280028, 0.0],
              [-3.3489583303703965, 8.174344541879137, 0.0],
              [-3.4166665950526833, 8.173355556228525, 0.0],
              [-3.4843748523005686, 8.172365529014645, 0.0],
              [-3.5520831053215653, 8.171374915923941, 0.0],
              [-3.619791357323188, 8.170384172642866, 0.0],
              [-3.6874996115129517, 8.169393754857873, 0.0],
              [-3.755207871098368, 8.168404118255406, 0.0],
              [-3.822916139286953, 8.167415718521921, 0.0],
              [-3.890624419286217, 8.166429011343865, 0.0],
              [-3.958332714303676, 8.16544445240769, 0.0],
              [-4.026041027546842, 8.164462497399846, 0.0],
              [-4.0937493622232335, 8.16348360200678, 0.0],
              [-4.1614577215403585, 8.162508221914948, 0.0],
              [-4.229166108705733, 8.161536812810793, 0.0],
              [-4.296874526926871, 8.160569830380775, 0.0],
              [-4.364582979411287, 8.159607730311336, 0.0],
              [-4.432291469366492, 8.158650968288926, 0.0],
              [-4.5, 8.1577, 0.0],
              [-4.567708113862296, 8.15675164164243, 0.0],
              [-4.635416227911793, 8.155802697184573, 0.0],
              [-4.7031243447253885, 8.154853622339997, 0.0],
              [-4.770832466879977, 8.153904872822267, 0.0],
              [-4.838540596952457, 8.152956904344958, 0.0],
              [-4.906248737519721, 8.152010172621628, 0.0],
              [-4.973956891158666, 8.151065133365849, 0.0],
              [-5.0416650604461895, 8.150122242291193, 0.0],
              [-5.1093732479591845, 8.14918195511122, 0.0],
              [-5.17708145627455, 8.148244727539502, 0.0],
              [-5.2447896879691775, 8.147311015289608, 0.0],
              [-5.312497945619967, 8.146381274075104, 0.0],
              [-5.380206231803813, 8.145455959609553, 0.0],
              [-5.447914549097607, 8.144535527606525, 0.0],
              [-5.515622900078252, 8.143620433779596, 0.0],
              [-5.58333128732264, 8.142711133842322, 0.0],
              [-5.651039713407667, 8.141808083508277, 0.0],
              [-5.71874818091023, 8.140911738491026, 0.0],
              [-5.786456692407222, 8.140022554504139, 0.0],
              [-5.854165250475541, 8.139140987261179, 0.0],
              [-5.921873857692083, 8.13826749247572, 0.0],
              [-5.9895825166337415, 8.137402525861322, 0.0],
              [-6.057291229877417, 8.136546543131564, 0.0],
              [-6.125, 8.1357, 0.0],
              [-6.192707882279421, 8.13485963458943, 0.0],
              [-6.260415795365709, 8.13402217634919, 0.0],
              [-6.328123740406396, 8.133188102745109, 0.0],
              [-6.39583171854901, 8.13235789124302, 0.0],
              [-6.463539730941077, 8.131532019308752, 0.0],
              [-6.531247778730128, 8.130710964408138, 0.0],
              [-6.598955863063691, 8.129895204007012, 0.0],
              [-6.6666639850892935, 8.129085215571202, 0.0],
              [-6.7343721459544685, 8.12828147656654, 0.0],
              [-6.802080346806742, 8.127484464458863, 0.0],
              [-6.869788588793639, 8.126694656713996, 0.0],
              [-6.937496873062695, 8.12591253079777, 0.0],
              [-7.005205200761436, 8.125138564176021, 0.0],
              [-7.07291357303739, 8.124373234314582, 0.0],
              [-7.140621991038086, 8.123617018679278, 0.0],
              [-7.208330455911052, 8.122870394735944, 0.0],
              [-7.27603896880382, 8.122133839950417, 0.0],
              [-7.343747530863914, 8.121407831788517, 0.0],
              [-7.411456143238869, 8.120692847716086, 0.0],
              [-7.479164807076209, 8.11998936519895, 0.0],
              [-7.546873523523462, 8.119297861702941, 0.0],
              [-7.6145822937281595, 8.11861881469389, 0.0],
              [-7.68229111883783, 8.117952701637636, 0.0],
              [-7.75, 8.1173, 0.0],
              [-7.817707786642137, 8.116657461371767, 0.0],
              [-7.8854156313782395, 8.11602180091841, 0.0],
              [-7.953123532768912, 8.115393474445673, 0.0],
              [-8.02083148937475, 8.114772937759284, 0.0],
              [-8.088539499756356, 8.114160646664986, 0.0],
              [-8.15624756247433, 8.113557056968514, 0.0],
              [-8.223955676089268, 8.112962624475603, 0.0],
              [-8.291663839161771, 8.11237780499199, 0.0],
              [-8.359372050252443, 8.111803054323417, 0.0],
              [-8.427080307921877, 8.111238828275612, 0.0],
              [-8.494788610730671, 8.110685582654316, 0.0],
              [-8.562496957239436, 8.110143773265268, 0.0],
              [-8.63020534600876, 8.109613855914201, 0.0],
              [-8.69791377559925, 8.109096286406857, 0.0],
              [-8.7656222445715, 8.108591520548963, 0.0],
              [-8.83333075148611, 8.108100014146263, 0.0],
              [-8.90103929490369, 8.107622223004496, 0.0],
              [-8.968747873384824, 8.107158602929388, 0.0],
              [-9.03645648549012, 8.106709609726687, 0.0],
              [-9.104165129780178, 8.106275699202126, 0.0],
              [-9.171873804815595, 8.10585732716144, 0.0],
              [-9.23958250915697, 8.105454949410362, 0.0],
              [-9.307291241364906, 8.10506902175464, 0.0],
              [-9.375, 8.1047, 0.0],
              [-9.442821261208566, 8.10434913298271, -0.000051220938506796604],
              [-9.510849541581496, 8.104016888909719, -0.00019597576472165658],
              [-9.579055272167025, 8.103702566632695, -0.00042090249468628403],
              [-9.647408884013391, 8.103405465003316, -0.0007126391444423862],
              [-9.71588080816883, 8.10312488287326, -0.0010578237300316675],
              [-9.784441475681579, 8.102860119094196, -0.0014430942674958328],
              [-9.853061317599867, 8.1026104725178, -0.0018550887728765876],
              [-9.921710764971941, 8.102375241995745, -0.002280445262215638],
              [-9.99036024884603, 8.10215372637971, -0.0027058017515546855],
              [-10.058980200270373, 8.101945224521366, -0.0031177962569354407],
              [-10.127541050293205, 8.101749035272391, -0.003503066794399608],
              [-10.196013229962764, 8.101564457484455, -0.0038482513799888876],
              [-10.264367170327283, 8.101390790009235, -0.004139988029744988],
              [-10.332573302435001, 8.101227331698405, -0.004364914759709618],
              [-10.40060205733415, 8.101073381403644, -0.004509669585924477],
              [-10.468423866072971, 8.10092823797662, -0.004560890524431274],
              [-10.5360091596997, 8.10079120026901, -0.004505215591271712],
              [-10.603328369262568, 8.100661567132486, -0.0043292828024874995],
              [-10.67035192580982, 8.100538637418731, -0.004019730174120337],
              [-10.737050260389681, 8.100421709979411, -0.0035631957222119347],
              [-10.803393804050394, 8.100310083666201, -0.0029463174628039904],
              [-10.869352987840193, 8.10020305733078, -0.002155733411938213],
              [-10.934898242807318, 8.100099929824824, -0.0011780815856563254],
              [-11.0, 8.1, 0.0],
              [-11.059502461922555, 8.09991808906817, 0.001179842976992527],
              [-11.118635782351568, 8.099852827545206, 0.00236650762021169],
              [-11.177424083799917, 8.099802817518809, 0.0035719509398717403],
              [-11.235891488780487, 8.099766661076691, 0.004808129946186917],
              [-11.29406211980616, 8.099742960306553, 0.006087001649371456],
              [-11.351960099389826, 8.099730317296109, 0.007420523059639609],
              [-11.409609550044364, 8.099727334133055, 0.008820651187205618],
              [-11.467034594282659, 8.099732612905106, 0.010299343042283712],
              [-11.524259354617596, 8.099744755699962, 0.011868555635088148],
              [-11.581307953562064, 8.099762364605334, 0.01354024597583317],
              [-11.638204513628938, 8.099784041708928, 0.015326371074733005],
              [-11.694973157331113, 8.099808389098445, 0.017238887942001912],
              [-11.75163800718146, 8.099834008861597, 0.019289753587854123],
              [-11.808223185692874, 8.099859503086085, 0.02149092502250389],
              [-11.864752815378235, 8.099883473859622, 0.02385435925616542],
              [-11.921251018750427, 8.09990452326991, 0.02639201329905301],
              [-11.977741918322334, 8.099921253404652, 0.029115844161380872],
              [-12.034249636606841, 8.099932266351562, 0.032037808853363256],
              [-12.090798296116837, 8.09993616419834, 0.0351698643852144],
              [-12.147412019365195, 8.099931549032696, 0.038523967767148545],
              [-12.204114928864806, 8.09991702294233, 0.042112076009379905],
              [-12.260931147128554, 8.099891188014956, 0.0459461461221228],
              [-12.317884796669324, 8.099852646338277, 0.0500381351155914],
              [-12.375, 8.0998, 0.0544],
              [-12.432379286938573, 8.099742721365526, 0.05901223890505455],
              [-12.489756903186084, 8.099690672626306, 0.0638190222774773],
              [-12.547132037588481, 8.099642485816002, 0.06881931849339723],
              [-12.60450387899172, 8.099596792968281, 0.07401209592894328],
              [-12.661871616241752, 8.099552226116806, 0.07939632296024451],
              [-12.719234438184532, 8.099507417295246, 0.08497096796342987],
              [-12.776591533666009, 8.099460998537262, 0.09073499931462839],
              [-12.83394209153214, 8.099411601876522, 0.09668738538996902],
              [-12.891285300628873, 8.099357859346686, 0.1028270945655807],
              [-12.948620349802162, 8.099298402981422, 0.10915309521759252],
              [-13.00594642789796, 8.099231864814392, 0.11566435572213338],
              [-13.063262723762218, 8.099156876879265, 0.12235984445533235],
              [-13.12056842624089, 8.099072071209703, 0.1292385297933183],
              [-13.177862724179928, 8.098976079839371, 0.13629938011222034],
              [-13.235144806425286, 8.098867534801936, 0.14354136378816737],
              [-13.292413861822915, 8.09874506813106, 0.15096344919728844],
              [-13.349669079218764, 8.098607311860409, 0.1585646047157125],
              [-13.406909647458795, 8.09845289802365, 0.16634379871956856],
              [-13.464134755388947, 8.098280458654441, 0.1742999995849856],
              [-13.521343591855189, 8.098088625786456, 0.18243217568809267],
              [-13.578535345703461, 8.097876031453353, 0.19073929540501855],
              [-13.635709205779717, 8.0976413076888, 0.1992203271118925],
              [-13.692864360929914, 8.097383086526461, 0.20787423918484324],
              [-13.750000000000002, 8.097100000000001, 0.21670000000000003],
              [-13.807455039222031, 8.096802441345668, 0.225760911414281],
              [-13.864900403916977, 8.096503806640365, 0.23501554403223318],
              [-13.922335476114549, 8.096202039756509, 0.24446210490615092],
              [-13.979759637844467, 8.095895084566514, 0.25409880108832866],
              [-14.03717227113645, 8.095580884942803, 0.26392383963106103],
              [-14.09457275802021, 8.095257384757787, 0.27393542758664235],
              [-14.15196048052547, 8.094922527883885, 0.2841317720073673],
              [-14.209334820681942, 8.094574258193514, 0.29451107994553005],
              [-14.26669516051935, 8.09421051955909, 0.30507155845342543],
              [-14.324040882067408, 8.093829255853032, 0.31581141458334777],
              [-14.381371367355827, 8.093428410947755, 0.32672885538759155],
              [-14.438685998414332, 8.093005928715678, 0.33782208791845114],
              [-14.49598415727264, 8.092559753029215, 0.3490893192282213],
              [-14.553265225960466, 8.092087827760786, 0.36052875636919623],
              [-14.610528586507524, 8.091588096782806, 0.37213860639367047],
              [-14.667773620943535, 8.09105850396769, 0.38391707635393857],
              [-14.72499971129822, 8.09049699318786, 0.3958623733022951],
              [-14.782206239601289, 8.08990150831573, 0.4079727042910344],
              [-14.839392587882461, 8.089269993223716, 0.42024627637245104],
              [-14.896558138171459, 8.088600391784237, 0.4326812965988393],
              [-14.953702272497994, 8.08789064786971, 0.4452759720224939],
              [-15.010824372891783, 8.087138705352547, 0.45802850969570913],
              [-15.067923821382548, 8.086342508105172, 0.47093711667077987],
              [-15.125, 8.0855, 0.484],
              [-15.182514561758286, 8.084620368794177, 0.49733876701912244],
              [-15.240012657912212, 8.083726369119288, 0.5108635819222624],
              [-15.29749389074666, 8.082815420365844, 0.5245720832348902],
              [-15.354957862546515, 8.081884941924361, 0.5384619094824765],
              [-15.41240417559666, 8.080932353185354, 0.5525306991904918],
              [-15.469832432181976, 8.079955073539338, 0.5667760908844063],
              [-15.527242234587355, 8.078950522376832, 0.5811957230896908],
              [-15.584633185097669, 8.077916119088345, 0.5957872343318154],
              [-15.642004885997812, 8.076849283064398, 0.6105482631362511],
              [-15.699356939572667, 8.075747433695502, 0.6254764480284678],
              [-15.756688948107112, 8.074607990372177, 0.6405694275339364],
              [-15.814000513886032, 8.073428372484932, 0.655824840178127],
              [-15.871291239194314, 8.072205999424284, 0.6712403244865104],
              [-15.928560726316842, 8.07093829058075, 0.686813518984557],
              [-15.985808577538497, 8.069622665344848, 0.7025420621977372],
              [-16.04303439514416, 8.068256543107085, 0.7184235926515214],
              [-16.10023778141873, 8.066837343257985, 0.7344557488713804],
              [-16.157418338647073, 8.065362485188057, 0.7506361693827842],
              [-16.21457566911408, 8.063829388287816, 0.7669624927112034],
              [-16.271709375104635, 8.062235471947785, 0.783432357382109],
              [-16.328819058903616, 8.06057815555847, 0.8000434019209709],
              [-16.38590432279592, 8.058854858510392, 0.8167932648532598],
              [-16.442964769066418, 8.057063000194061, 0.8336795847044459],
              [-16.5, 8.0552, 0.8507],
              [-16.55755510069376, 8.05326617919984, 0.8680382962724195],
              [-16.615088313362786, 8.05129791653024, 0.8855520237263941],
              [-16.67259949901407, 8.049292404508572, 0.903238050881367],
              [-16.730088518654625, 8.047246835652215, 0.9210932462567811],
              [-16.787555233291457, 8.045158402478544, 0.9391144783720797],
              [-16.84499950393156, 8.043024297504937, 0.9572986157467057],
              [-16.90242119158195, 8.04084171324877, 0.9756425269001022],
              [-16.959820157249634, 8.03860784222742, 0.9941430803517118],
              [-17.017196261941606, 8.03631987695826, 1.0127971446209783],
              [-17.074549366664876, 8.03397500995867, 1.0316015882273437],
              [-17.131879332426458, 8.031570433746026, 1.0505532796902521],
              [-17.189186020233343, 8.029103340837706, 1.0696490875291458],
              [-17.246469291092545, 8.026570923751082, 1.088885880263468],
              [-17.303729006011068, 8.023970375003534, 1.1082605264126615],
              [-17.36096502599591, 8.021298887112437, 1.1277698944961696],
              [-17.41817721205409, 8.018553652595168, 1.1474108530334357],
              [-17.4753654251926, 8.015731863969105, 1.1671802705439023],
              [-17.53252952641845, 8.012830713751619, 1.1870750155470124],
              [-17.58966937673865, 8.009847394460097, 1.2070919565622096],
              [-17.646784837160194, 8.0067790986119, 1.2272279621089361],
              [-17.7038757686901, 8.003623018724417, 1.2474799007066353],
              [-17.760942032335368, 8.000376347315024, 1.2678446408747501],
              [-17.817983489102996, 7.997036276901093, 1.2883190511327243],
              [-17.875, 7.9936, 1.3089],
              [-17.93257272545049, 7.990050101982633, 1.3298230597909495],
              [-17.99012047415872, 7.986440374333574, 1.3509026879284485],
              [-18.047643319331222, 7.982768203678687, 1.372135244936889],
              [-18.105141334174558, 7.979030976643852, 1.3935170913406631],
              [-18.16261459189527, 7.975226079854934, 1.415044587664163],
              [-18.220063165699905, 7.971350899937811, 1.4367140944317809],
              [-18.277487128795023, 7.967402823518351, 1.4585219721679086],
              [-18.334886554387154, 7.963379237222428, 1.4804645813969382],
              [-18.392261515682865, 7.959277527675912, 1.502538282643262],
              [-18.449612085888692, 7.955095081504676, 1.5247394364312719],
              [-18.506938338211192, 7.950829285334592, 1.5470644032853595],
              [-18.564240345856902, 7.946477525791532, 1.5695095437299176],
              [-18.621518182032375, 7.942037189501367, 1.5920712182893377],
              [-18.678771919944168, 7.9375056630899685, 1.6147457874880127],
              [-18.736001632798825, 7.93288033318321, 1.6375296118503337],
              [-18.793207393802884, 7.928158586406961, 1.6604190519006927],
              [-18.850389276162915, 7.923337809387096, 1.6834104681634825],
              [-18.90754735308544, 7.9184153887494855, 1.7065002211630953],
              [-18.964681697777024, 7.913388711120002, 1.7296846714239222],
              [-19.021792383444218, 7.908255163124517, 1.7529601794703558],
              [-19.078879483293566, 7.903012131388903, 1.776323105826789],
              [-19.13594307053161, 7.897657002539029, 1.7997698110176124],
              [-19.192983218364905, 7.892187163200771, 1.8232966555672188],
              [-19.25, 7.8866, 1.8469000000000002],
              [-19.30757081225919, 7.880854132479753, 1.8708487894572945],
              [-19.365115313910508, 7.875023103407899, 1.8949313845209528],
              [-19.422633782737332, 7.869104642729465, 1.9191435355396251],
              [-19.48012649652304, 7.863096480389471, 1.9434809928619623],
              [-19.537593733051004, 7.856996346332944, 1.9679395068366148],
              [-19.595035770104595, 7.850801970504908, 1.9925148278122327],
              [-19.65245288546719, 7.844511082850388, 2.017202706137467],
              [-19.709845356922166, 7.838121413314406, 2.041998892160966],
              [-19.767213462252908, 7.8316306918419905, 2.0668991362313847],
              [-19.824557479242777, 7.825036648378161, 2.0918991886973695],
              [-19.88187768567515, 7.818337012867945, 2.116994799907572],
              [-19.939174359333414, 7.811529515256366, 2.142181720210643],
              [-19.996447778000928, 7.80461188548845, 2.167455699955233],
              [-20.05369821946108, 7.797581853509218, 2.192812489489992],
              [-20.110925961497237, 7.790437149263697, 2.2182478391635714],
              [-20.16813128189278, 7.78317550269691, 2.24375749932462],
              [-20.225314458431082, 7.775794643753883, 2.2693372203217903],
              [-20.282475768895523, 7.76829230237964, 2.294982752503731],
              [-20.339615491069473, 7.760666208519206, 2.3206898462190946],
              [-20.396733902736308, 7.752914092117601, 2.34645425181653],
              [-20.453831281679403, 7.745033683119856, 2.372271719644687],
              [-20.51090790568213, 7.73702271147099, 2.3981380000522177],
              [-20.567964052527874, 7.72887890711603, 2.424048843387772],
              [-20.625, 7.7206, 2.45],
              [-20.682549537574737, 7.712119230998699, 2.476267341639777],
              [-20.740073595797387, 7.70352741607098, 2.5026379128960805],
              [-20.79757259136724, 7.694823066645559, 2.5291071645725096],
              [-20.85504694098361, 7.686004694151156, 2.5556705474726638],
              [-20.91249706134578, 7.677070810016484, 2.5823235124001407],
              [-20.969923369153058, 7.66801992567026, 2.60906151015854],
              [-21.02732628110475, 7.658850552541203, 2.6358799915514592],
              [-21.084706213900155, 7.6495612020580275, 2.662774407382499],
              [-21.142063584238564, 7.640150385649452, 2.6897402084552566],
              [-21.199398808819275, 7.630616614744191, 2.716772845573332],
              [-21.25671230434161, 7.620958400770963, 2.743867769540323],
              [-21.314004487504846, 7.611174255158485, 2.7710204311598288],
              [-21.371275775008293, 7.601262689335469, 2.798226281235448],
              [-21.42852658355126, 7.591222214730637, 2.8254807705707794],
              [-21.485757329833028, 7.581051342772702, 2.8527793499694214],
              [-21.54296843055291, 7.570748584890387, 2.8801174702349743],
              [-21.600160302410202, 7.560312452512401, 2.9074905821710346],
              [-21.657333362104215, 7.549741457067466, 2.934894136581203],
              [-21.714488026334223, 7.539034109984293, 2.962323584269077],
              [-21.771624711799557, 7.528188922691603, 2.989774376038257],
              [-21.828743835199493, 7.517204406618113, 3.0172419626923404],
              [-21.885845813233356, 7.506079073192539, 3.044721795034927],
              [-21.94293106260042, 7.494811433843595, 3.072209323869613],
              [-22.0, 7.4834000000000005, 3.0997000000000003],
              [-22.057514387449764, 7.471757067997424, 3.1274509273191535],
              [-22.1150055205141, 7.459982801073041, 3.155270752617369],
              [-22.17247392928767, 7.4480765958703685, 3.1831547139885785],
              [-22.229920143865122, 7.436037849032924, 3.211098049526714],
              [-22.287344694341108, 7.423865957204225, 3.239095997325709],
              [-22.344748110810304, 7.411560317027794, 3.2671437954794977],
              [-22.402130923367345, 7.399120325147142, 3.2952366820820087],
              [-22.4594936621069, 7.386545378205792, 3.3233698952271755],
              [-22.51683685712361, 7.373834872847262, 3.351538673008932],
              [-22.574161038512145, 7.360988205715071, 3.37973825352121],
              [-22.63146673636716, 7.3480047734527325, 3.4079638748579413],
              [-22.688754480783302, 7.33488397270377, 3.436210775113059],
              [-22.746024801855235, 7.321625200111699, 3.4644741923804956],
              [-22.803278229677602, 7.308227852320039, 3.4927493647541823],
              [-22.860515294345078, 7.294691325972306, 3.5210315303280537],
              [-22.917736525952304, 7.28101501771202, 3.549315927196041],
              [-22.97494245459394, 7.2671983241827, 3.5775977934520755],
              [-23.03213361036465, 7.253240642027864, 3.605872367190092],
              [-23.089310523359075, 7.239141367891026, 3.634134886504021],
              [-23.14647372367188, 7.224899898415709, 3.662380589487795],
              [-23.20362374139772, 7.21051563024543, 3.6906047142353486],
              [-23.260761106631243, 7.195987960023706, 3.718802498840612],
              [-23.317886349467123, 7.181316284394058, 3.746969181397518],
              [-23.375, 7.166499999999999, 3.7751],
              [-23.432467565639357, 7.151441630517928, 3.803410021543767],
              [-23.489915300329628, 7.136237215432451, 3.8317504250225083],
              [-23.54734382253259, 7.120887302892835, 3.8601165039485266],
              [-23.604753750709985, 7.10539244104834, 3.888503551834122],
              [-23.66214570332359, 7.089753178048232, 3.9169068621915946],
              [-23.71952029883514, 7.073970062041775, 3.9453217285332434],
              [-23.77687815570642, 7.058043641178229, 3.9737434443713715],
              [-23.83421989239918, 7.04197446360686, 4.002167303218278],
              [-23.89154612737517, 7.025763077476933, 4.030588598586265],
              [-23.948857479096166, 7.00941003093771, 4.059002623987632],
              [-24.006154566023916, 6.992915872138452, 4.087404672934679],
              [-24.06343800662018, 6.976281149228426, 4.115790038939708],
              [-24.12070841934672, 6.959506410356894, 4.144154015515018],
              [-24.177966422665293, 6.942592203673117, 4.17249189617291],
              [-24.235212635037662, 6.925539077326365, 4.200798974425687],
              [-24.292447674925583, 6.908347579465895, 4.229070543785646],
              [-24.34967216079082, 6.891018258240975, 4.25730189776509],
              [-24.406886711095126, 6.873551661800864, 4.285488329876317],
              [-24.46409194430027, 6.855948338294831, 4.313625133631632],
              [-24.521288478867994, 6.838208835872134, 4.341707602543331],
              [-24.57847693326007, 6.8203337026820385, 4.3697310301237176],
              [-24.63565792593826, 6.802323486873809, 4.397690709885091],
              [-24.69283207536432, 6.78417873659671, 4.425581935339752],
              [-24.75, 6.7659, 4.4534],
              [-24.80741160304579, 6.747396841287694, 4.481299719400317],
              [-24.8648079604311, 6.728742880567125, 4.50918890372572],
              [-24.922189728939124, 6.70993979627869, 4.537063261679309],
              [-24.979557565353065, 6.6909892668627995, 4.564918501964179],
              [-25.036912126456123, 6.671892970759854, 4.59275033328343],
              [-25.09425406903149, 6.652652586410256, 4.620554464340154],
              [-25.151584049862365, 6.633269792254411, 4.648326603837452],
              [-25.208902725731953, 6.61374626673272, 4.676062460478418],
              [-25.26621075342345, 6.594083688285589, 4.703757742966152],
              [-25.32350878972005, 6.574283735353419, 4.731408160003749],
              [-25.38079749140497, 6.554348086376615, 4.759009420294305],
              [-25.438077515261377, 6.53427841979558, 4.786557232540919],
              [-25.495349518072494, 6.5140764140507175, 4.814047305446687],
              [-25.552614156621516, 6.493743747582431, 4.841475347714705],
              [-25.609872087691635, 6.473282098831125, 4.868837068048071],
              [-25.667123968066043, 6.452693146237198, 4.896128175149881],
              [-25.724370454527968, 6.431978568241061, 4.923344377723234],
              [-25.781612203860583, 6.4111400432831145, 4.950481384471225],
              [-25.83884987284708, 6.390179249803758, 4.97753490409695],
              [-25.896084118270686, 6.3690978662434015, 5.004500645303509],
              [-25.953315596914578, 6.347897571042441, 5.031374316793994],
              [-26.010544965561966, 6.326580042641287, 5.058151627271509],
              [-26.067772880996042, 6.305146959480339, 5.084828285439145],
              [-26.125, 6.2836, 5.1114],
              [-26.182351381938073, 6.261874194640107, 5.137954337414634],
              [-26.23969260437817, 6.240003222002648, 5.164459040917093],
              [-26.297024344620162, 6.217989792313536, 5.190910451842267],
              [-26.354347279963918, 6.195836615798684, 5.217304911525039],
              [-26.41166208770929, 6.173546402684002, 5.243638761300297],
              [-26.468969445156162, 6.151121863195402, 5.269908342502923],
              [-26.526270029604376, 6.128565707558795, 5.296109996467806],
              [-26.583564518353818, 6.105880646000093, 5.322240064529829],
              [-26.64085358870433, 6.083069388745209, 5.348294888023879],
              [-26.698137917955805, 6.060134646020056, 5.374270808284841],
              [-26.755418183408075, 6.037079128050541, 5.400164166647601],
              [-26.81269506236103, 6.0139055450625785, 5.425971304447043],
              [-26.869969232114528, 5.990616607282082, 5.451688563018054],
              [-26.927241369968428, 5.967215024934959, 5.477312283695521],
              [-26.984512153222596, 5.9437035082471255, 5.502838807814326],
              [-27.041782259176905, 5.920084767444491, 5.528264476709359],
              [-27.099052365131207, 5.896361512752968, 5.553585631715501],
              [-27.156323148385383, 5.872536454398467, 5.57879861416764],
              [-27.213595286239286, 5.848612302606901, 5.603899765400662],
              [-27.270869455992784, 5.824591767604181, 5.628885426749453],
              [-27.32814633494573, 5.800477559616219, 5.653751939548894],
              [-27.385426600398013, 5.776272388868928, 5.678495645133876],
              [-27.442710929649476, 5.751978965588217, 5.703112884839283],
              [-27.499999999999996, 5.727599999999999, 5.727599999999999],
              [-27.557289070350514, 5.703112884839283, 5.751978965588216],
              [-27.614573399601984, 5.678495645133877, 5.776272388868928],
              [-27.671853665054265, 5.653751939548896, 5.80047755961622],
              [-27.72913054400722, 5.628885426749452, 5.824591767604182],
              [-27.786404713760714, 5.603899765400663, 5.8486123026069015],
              [-27.84367685161461, 5.578798614167642, 5.872536454398467],
              [-27.900947634868782, 5.553585631715501, 5.896361512752969],
              [-27.958217740823088, 5.528264476709358, 5.920084767444491],
              [-28.015487846777397, 5.502838807814326, 5.9437035082471255],
              [-28.072758630031565, 5.477312283695521, 5.9672150249349585],
              [-28.130030767885472, 5.451688563018055, 5.990616607282082],
              [-28.187304937638967, 5.425971304447043, 6.013905545062579],
              [-28.244581816591918, 5.400164166647601, 6.037079128050541],
              [-28.301862082044195, 5.374270808284841, 6.060134646020056],
              [-28.35914641129566, 5.348294888023879, 6.08306938874521],
              [-28.41643548164618, 5.322240064529829, 6.105880646000093],
              [-28.473729970395617, 5.296109996467806, 6.1285657075587965],
              [-28.531030554843838, 5.269908342502924, 6.151121863195403],
              [-28.5883379122907, 5.243638761300297, 6.1735464026840035],
              [-28.645652720036075, 5.217304911525041, 6.195836615798685],
              [-28.70297565537983, 5.190910451842268, 6.217989792313537],
              [-28.76030739562183, 5.164459040917093, 6.240003222002649],
              [-28.817648618061924, 5.137954337414632, 6.261874194640105],
              [-28.875, 5.1114, 6.2836],
              [-28.932227119003958, 5.084828285439144, 6.3051469594803375],
              [-28.989455034438038, 5.058151627271509, 6.326580042641286],
              [-29.046684403085415, 5.031374316793995, 6.347897571042441],
              [-29.103915881729307, 5.004500645303508, 6.369097866243399],
              [-29.16115012715292, 4.9775349040969505, 6.390179249803758],
              [-29.21838779613942, 4.9504813844712245, 6.4111400432831145],
              [-29.27562954547203, 4.923344377723233, 6.431978568241061],
              [-29.33287603193395, 4.896128175149881, 6.4526931462372],
              [-29.39012791230837, 4.868837068048071, 6.473282098831125],
              [-29.447385843378484, 4.841475347714705, 6.493743747582432],
              [-29.504650481927502, 4.814047305446686, 6.5140764140507175],
              [-29.561922484738623, 4.786557232540918, 6.53427841979558],
              [-29.61920250859503, 4.759009420294305, 6.554348086376615],
              [-29.67649121027995, 4.731408160003749, 6.5742837353534185],
              [-29.73378924657655, 4.703757742966153, 6.59408368828559],
              [-29.791097274268044, 4.676062460478418, 6.61374626673272],
              [-29.848415950137635, 4.648326603837452, 6.633269792254411],
              [-29.905745930968514, 4.620554464340155, 6.652652586410257],
              [-29.96308787354388, 4.592750333283429, 6.671892970759854],
              [-30.020442434646935, 4.564918501964179, 6.6909892668628],
              [-30.077810271060873, 4.537063261679309, 6.709939796278691],
              [-30.135192039568903, 4.509188903725719, 6.7287428805671246],
              [-30.19258839695421, 4.481299719400316, 6.747396841287694],
              [-30.25, 4.4534, 6.7659],
              [-30.30716792463568, 4.425581935339752, 6.784178736596709],
              [-30.36434207406173, 4.39769070988509, 6.802323486873808],
              [-30.42152306673993, 4.369731030123716, 6.820333702682038],
              [-30.47871152113201, 4.341707602543331, 6.838208835872134],
              [-30.53590805569974, 4.313625133631632, 6.85594833829483],
              [-30.59311328890487, 4.285488329876317, 6.873551661800864],
              [-30.650327839209176, 4.25730189776509, 6.891018258240975],
              [-30.70755232507441, 4.229070543785645, 6.908347579465897],
              [-30.764787364962338, 4.200798974425687, 6.925539077326365],
              [-30.822033577334704, 4.172491896172911, 6.942592203673119],
              [-30.879291580653277, 4.144154015515018, 6.959506410356893],
              [-30.936561993379822, 4.115790038939707, 6.976281149228427],
              [-30.993845433976084, 4.087404672934679, 6.992915872138452],
              [-31.051142520903838, 4.059002623987633, 7.00941003093771],
              [-31.108453872624825, 4.030588598586265, 7.025763077476934],
              [-31.165780107600824, 4.002167303218279, 7.041974463606861],
              [-31.223121844293587, 3.9737434443713715, 7.05804364117823],
              [-31.280479701164857, 3.9453217285332434, 7.0739700620417745],
              [-31.337854296676422, 3.9169068621915946, 7.089753178048233],
              [-31.395246249290015, 3.8885035518341224, 7.105392441048342],
              [-31.452656177467418, 3.860116503948527, 7.120887302892834],
              [-31.510084699670376, 3.831750425022509, 7.136237215432453],
              [-31.56753243436065, 3.8034100215437676, 7.151441630517928],
              [-31.625, 3.7751, 7.166500000000001],
              [-31.682113650532877, 3.746969181397518, 7.1813162843940574],
              [-31.739238893368746, 3.718802498840612, 7.195987960023707],
              [-31.79637625860228, 3.6906047142353486, 7.21051563024543],
              [-31.85352627632812, 3.662380589487796, 7.2248998984157105],
              [-31.910689476640922, 3.634134886504021, 7.239141367891026],
              [-31.967866389635347, 3.605872367190092, 7.253240642027863],
              [-32.02505754540606, 3.5775977934520764, 7.267198324182701],
              [-32.08226347404769, 3.54931592719604, 7.281015017712019],
              [-32.13948470565492, 3.5210315303280537, 7.294691325972307],
              [-32.1967217703224, 3.492749364754183, 7.308227852320039],
              [-32.253975198144765, 3.464474192380495, 7.321625200111699],
              [-32.3112455192167, 3.436210775113059, 7.33488397270377],
              [-32.36853326363284, 3.4079638748579413, 7.348004773452733],
              [-32.425838961487855, 3.37973825352121, 7.360988205715071],
              [-32.483163142876386, 3.3515386730089323, 7.3738348728472625],
              [-32.5405063378931, 3.3233698952271755, 7.386545378205792],
              [-32.597869076632655, 3.2952366820820087, 7.399120325147143],
              [-32.6552518891897, 3.267143795479497, 7.411560317027792],
              [-32.71265530565889, 3.23909599732571, 7.423865957204226],
              [-32.770079856134885, 3.2110980495267145, 7.436037849032923],
              [-32.82752607071233, 3.183154713988578, 7.4480765958703685],
              [-32.88499447948589, 3.155270752617369, 7.45998280107304],
              [-32.94248561255024, 3.127450927319154, 7.471757067997426],
              [-33.0, 3.0997, 7.4834],
              [-33.057068937399585, 3.0722093238696138, 7.494811433843595],
              [-33.11415418676665, 3.044721795034926, 7.506079073192538],
              [-33.1712561648005, 3.0172419626923404, 7.517204406618113],
              [-33.22837528820044, 2.989774376038257, 7.528188922691603],
              [-33.28551197366578, 2.962323584269077, 7.539034109984294],
              [-33.34266663789579, 2.934894136581203, 7.549741457067464],
              [-33.3998396975898, 2.9074905821710346, 7.560312452512401],
              [-33.457031569447096, 2.880117470234974, 7.570748584890387],
              [-33.51424267016697, 2.8527793499694214, 7.581051342772705],
              [-33.57147341644875, 2.825480770570779, 7.591222214730637],
              [-33.62872422499171, 2.798226281235448, 7.601262689335469],
              [-33.685995512495154, 2.7710204311598283, 7.611174255158483],
              [-33.743287695658395, 2.743867769540323, 7.620958400770963],
              [-33.80060119118072, 2.716772845573332, 7.6306166147441905],
              [-33.85793641576144, 2.689740208455257, 7.640150385649452],
              [-33.915293786099845, 2.662774407382499, 7.6495612020580275],
              [-33.97267371889525, 2.6358799915514592, 7.658850552541203],
              [-34.03007663084694, 2.60906151015854, 7.6680199256702615],
              [-34.087502938654225, 2.5823235124001407, 7.677070810016485],
              [-34.1449530590164, 2.5556705474726638, 7.686004694151157],
              [-34.202427408632765, 2.5291071645725096, 7.694823066645559],
              [-34.25992640420261, 2.5026379128960805, 7.70352741607098],
              [-34.31745046242526, 2.476267341639777, 7.712119230998698],
              [-34.375, 2.45, 7.7206],
              [-34.43203594747212, 2.424048843387772, 7.72887890711603],
              [-34.48909209431786, 2.3981380000522172, 7.73702271147099],
              [-34.54616871832061, 2.372271719644687, 7.745033683119857],
              [-34.60326609726369, 2.3464542518165294, 7.752914092117602],
              [-34.660384508930534, 2.320689846219095, 7.760666208519206],
              [-34.717524231104484, 2.294982752503732, 7.768292302379641],
              [-34.774685541568914, 2.2693372203217903, 7.775794643753883],
              [-34.831868718107216, 2.2437574993246203, 7.783175502696911],
              [-34.889074038502756, 2.218247839163571, 7.790437149263697],
              [-34.946301780538924, 2.1928124894899916, 7.797581853509217],
              [-35.00355222199907, 2.167455699955233, 7.804611885488449],
              [-35.06082564066659, 2.142181720210643, 7.811529515256366],
              [-35.11812231432484, 2.116994799907572, 7.818337012867945],
              [-35.17544252075723, 2.091899188697369, 7.825036648378161],
              [-35.232786537747096, 2.0668991362313838, 7.831630691841989],
              [-35.29015464307783, 2.0419988921609664, 7.838121413314406],
              [-35.34754711453281, 2.0172027061374664, 7.844511082850387],
              [-35.404964229895405, 1.9925148278122322, 7.850801970504906],
              [-35.462406266948996, 1.9679395068366143, 7.856996346332942],
              [-35.51987350347696, 1.943480992861962, 7.86309648038947],
              [-35.577366217262664, 1.9191435355396251, 7.869104642729464],
              [-35.63488468608949, 1.8949313845209532, 7.875023103407901],
              [-35.69242918774081, 1.8708487894572947, 7.880854132479752],
              [-35.75, 1.8468999999999998, 7.8866],
              [-35.8070167816351, 1.8232966555672188, 7.892187163200772],
              [-35.8640569294684, 1.7997698110176124, 7.89765700253903],
              [-35.92112051670644, 1.7763231058267888, 7.903012131388902],
              [-35.97820761655578, 1.7529601794703558, 7.908255163124517],
              [-36.03531830222297, 1.7296846714239225, 7.913388711120001],
              [-36.09245264691456, 1.706500221163095, 7.9184153887494855],
              [-36.14961072383709, 1.683410468163483, 7.923337809387097],
              [-36.206792606197126, 1.6604190519006927, 7.928158586406962],
              [-36.26399836720118, 1.6375296118503337, 7.93288033318321],
              [-36.32122808005583, 1.6147457874880122, 7.9375056630899685],
              [-36.37848181796762, 1.592071218289338, 7.942037189501367],
              [-36.435759654143105, 1.5695095437299176, 7.946477525791532],
              [-36.493061661788815, 1.5470644032853595, 7.950829285334594],
              [-36.55038791411131, 1.5247394364312719, 7.955095081504677],
              [-36.60773848431714, 1.502538282643262, 7.959277527675912],
              [-36.66511344561285, 1.4804645813969386, 7.963379237222428],
              [-36.722512871204984, 1.458521972167909, 7.967402823518354],
              [-36.77993683430009, 1.4367140944317809, 7.9713508999378115],
              [-36.83738540810473, 1.415044587664163, 7.975226079854935],
              [-36.894858665825446, 1.3935170913406636, 7.979030976643853],
              [-36.952356680668785, 1.3721352449368889, 7.982768203678687],
              [-37.00987952584129, 1.3509026879284485, 7.986440374333574],
              [-37.067427274549516, 1.3298230597909495, 7.990050101982634],
              [-37.125, 1.3089000000000002, 7.993600000000001],
              [-37.182016510897014, 1.2883190511327243, 7.997036276901093],
              [-37.23905796766463, 1.2678446408747504, 8.000376347315024],
              [-37.29612423130989, 1.2474799007066355, 8.003623018724419],
              [-37.353215162839795, 1.2272279621089361, 8.006779098611904],
              [-37.41033062326135, 1.2070919565622096, 8.009847394460097],
              [-37.46747047358154, 1.1870750155470124, 8.012830713751619],
              [-37.52463457480739, 1.1671802705439023, 8.015731863969105],
              [-37.58182278794591, 1.1474108530334357, 8.018553652595168],
              [-37.63903497400409, 1.1277698944961698, 8.021298887112437],
              [-37.69627099398894, 1.1082605264126615, 8.023970375003534],
              [-37.75353070890746, 1.088885880263468, 8.026570923751082],
              [-37.81081397976666, 1.0696490875291458, 8.029103340837706],
              [-37.86812066757355, 1.0505532796902521, 8.031570433746026],
              [-37.925450633335124, 1.0316015882273437, 8.03397500995867],
              [-37.982803738058394, 1.0127971446209783, 8.03631987695826],
              [-38.04017984275037, 0.9941430803517121, 8.03860784222742],
              [-38.09757880841805, 0.9756425269001022, 8.04084171324877],
              [-38.15500049606844, 0.9572986157467057, 8.043024297504937],
              [-38.21244476670854, 0.9391144783720797, 8.045158402478544],
              [-38.26991148134536, 0.9210932462567812, 8.047246835652214],
              [-38.327400500985924, 0.903238050881367, 8.04929240450857],
              [-38.38491168663722, 0.8855520237263941, 8.051297916530238],
              [-38.442444899306224, 0.8680382962724195, 8.05326617919984],
              [-38.5, 0.8507, 8.0552],
              [-38.55703523093357, 0.8336795847044458, 8.057063000194061],
              [-38.614095677204084, 0.8167932648532598, 8.058854858510392],
              [-38.67118094109639, 0.8000434019209708, 8.060578155558469],
              [-38.72829062489537, 0.783432357382109, 8.062235471947785],
              [-38.785424330885924, 0.7669624927112035, 8.063829388287818],
              [-38.84258166135293, 0.7506361693827841, 8.065362485188055],
              [-38.89976221858127, 0.7344557488713802, 8.066837343257983],
              [-38.95696560485583, 0.7184235926515213, 8.068256543107085],
              [-39.01419142246151, 0.702542062197737, 8.069622665344848],
              [-39.07143927368316, 0.686813518984557, 8.07093829058075],
              [-39.12870876080568, 0.6712403244865104, 8.072205999424284],
              [-39.18599948611397, 0.655824840178127, 8.07342837248493],
              [-39.243311051892896, 0.6405694275339364, 8.074607990372177],
              [-39.30064306042733, 0.6254764480284678, 8.075747433695502],
              [-39.357995114002186, 0.6105482631362509, 8.0768492830644],
              [-39.41536681490233, 0.5957872343318154, 8.077916119088345],
              [-39.47275776541264, 0.5811957230896906, 8.07895052237683],
              [-39.530167567818026, 0.5667760908844063, 8.07995507353934],
              [-39.58759582440335, 0.5525306991904918, 8.080932353185354],
              [-39.645042137453494, 0.5384619094824766, 8.081884941924363],
              [-39.702506109253335, 0.5245720832348901, 8.082815420365844],
              [-39.75998734208779, 0.5108635819222624, 8.083726369119288],
              [-39.817485438241704, 0.49733876701912244, 8.084620368794177],
              [-39.875, 0.484, 8.0855],
              [-39.93207617861746, 0.4709371166707797, 8.086342508105172],
              [-39.98917562710821, 0.4580285096957092, 8.087138705352547],
              [-40.04629772750201, 0.44527597202249386, 8.08789064786971],
              [-40.10344186182855, 0.43268129659883925, 8.088600391784237],
              [-40.16060741211754, 0.42024627637245093, 8.089269993223716],
              [-40.21779376039871, 0.4079727042910344, 8.08990150831573],
              [-40.275000288701776, 0.39586237330229507, 8.090496993187859],
              [-40.332226379056465, 0.3839170763539387, 8.091058503967691],
              [-40.38947141349247, 0.37213860639367047, 8.091588096782804],
              [-40.44673477403954, 0.3605287563691962, 8.092087827760786],
              [-40.504015842727355, 0.34908931922822123, 8.092559753029214],
              [-40.561314001585664, 0.3378220879184512, 8.093005928715678],
              [-40.618628632644175, 0.32672885538759144, 8.093428410947755],
              [-40.67595911793259, 0.3158114145833478, 8.093829255853034],
              [-40.73330483948065, 0.30507155845342543, 8.094210519559091],
              [-40.790665179318054, 0.29451107994553005, 8.094574258193514],
              [-40.84803951947453, 0.2841317720073673, 8.094922527883886],
              [-40.90542724197979, 0.2739354275866424, 8.095257384757787],
              [-40.962827728863545, 0.263923839631061, 8.095580884942802],
              [-41.02024036215553, 0.2540988010883287, 8.095895084566514],
              [-41.077664523885446, 0.24446210490615086, 8.096202039756506],
              [-41.13509959608303, 0.23501554403223318, 8.096503806640365],
              [-41.19254496077797, 0.22576091141428095, 8.096802441345668],
              [-41.25, 0.2167, 8.0971],
              [-41.30713563907009, 0.20787423918484327, 8.09738308652646],
              [-41.36429079422028, 0.1992203271118925, 8.0976413076888],
              [-41.42146465429654, 0.19073929540501858, 8.097876031453353],
              [-41.478656408144815, 0.18243217568809258, 8.098088625786456],
              [-41.535865244611045, 0.17429999958498557, 8.098280458654441],
              [-41.5930903525412, 0.16634379871956853, 8.098452898023647],
              [-41.650330920781236, 0.1585646047157125, 8.098607311860409],
              [-41.70758613817709, 0.15096344919728844, 8.098745068131063],
              [-41.76485519357472, 0.14354136378816737, 8.098867534801936],
              [-41.82213727582007, 0.13629938011222034, 8.098976079839371],
              [-41.87943157375911, 0.12923852979331832, 8.099072071209703],
              [-41.936737276237785, 0.1223598444553323, 8.099156876879265],
              [-41.99405357210205, 0.1156643557221334, 8.099231864814392],
              [-42.051379650197845, 0.1091530952175925, 8.09929840298142],
              [-42.108714699371134, 0.1028270945655807, 8.099357859346686],
              [-42.16605790846786, 0.09668738538996902, 8.099411601876522],
              [-42.223408466333986, 0.09073499931462838, 8.099460998537264],
              [-42.28076556181547, 0.08497096796342994, 8.09950741729525],
              [-42.338128383758246, 0.07939632296024454, 8.099552226116808],
              [-42.39549612100828, 0.07401209592894328, 8.099596792968281],
              [-42.45286796241152, 0.06881931849339723, 8.099642485816002],
              [-42.510243096813916, 0.0638190222774773, 8.099690672626307],
              [-42.56762071306143, 0.059012238905054575, 8.099742721365526],
              [-42.625, 0.054400000000000004, 8.099800000000002],
              [-42.681403882407466, 0.05005220073602547, 8.099856043102514],
              [-42.73634727716529, 0.04599996240900099, 8.099904184330297],
              [-42.790039868766286, 0.04222765871642508, 8.099944935483233],
              [-42.84269134170331, 0.03871966335579642, 8.099978808361202],
              [-42.894511380469226, 0.035460350024613584, 8.100006314764094],
              [-42.94570966955688, 0.03243409242037519, 8.10002796649179],
              [-42.99649589345913, 0.02962526424057988, 8.100044275344176],
              [-43.04707973666878, 0.0270182391827262, 8.100055753121136],
              [-43.097670883678745, 0.024597390944312826, 8.100062911622551],
              [-43.14847901898183, 0.02234709322283832, 8.100066262648308],
              [-43.1997138270709, 0.020251719715801315, 8.100066317998296],
              [-43.251584992438815, 0.01829564412070043, 8.100063589472391],
              [-43.304302199578395, 0.016463240135034248, 8.100058588870478],
              [-43.35807513298252, 0.014738881456301391, 8.100051827992448],
              [-43.41311347714403, 0.013106941782000465, 8.100043818638179],
              [-43.46962691655576, 0.011551794809630093, 8.10003507260756],
              [-43.52782513571059, 0.010057814236688889, 8.10002610170047],
              [-43.58791781910135, 0.00860937376067544, 8.100017417716796],
              [-43.650114651220875, 0.007190847079088362, 8.10000953245642],
              [-43.714625316562035, 0.005786607889426274, 8.100002957719232],
              [-43.78165949961769, 0.004381029889187796, 8.099998205305111],
              [-43.85142688488066, 0.00295848677587151, 8.099995787013942],
              [-43.92413715684381, 0.0015033522469760422, 8.09999621464561],
              [-44.0, 0.0, 8.1],
              [-44.16777278723189, -0.002939248247585182, 8.100010806059732],
              [-44.34700395239144, -0.005378435356639804, 8.100019773659398],
              [-44.53710601563596, -0.007350898736399233, 8.100027025363001],
              [-44.737491497122775, -0.00888997579609885, 8.100032683734545],
              [-44.94757291700918, -0.010029003944974014, 8.100036871338032],
              [-45.166762795452506, -0.010801320592260103, 8.100039710737473],
              [-45.39447365261005, -0.011240263147192482, 8.100041324496864],
              [-45.63011800863913, -0.01137916901900653, 8.100041835180217],
              [-45.87310838369706, -0.011251375616937608, 8.100041365351535],
              [-46.12285729794114, -0.01089022035022109, 8.100040037574818],
              [-46.378777271528705, -0.010329040628092355, 8.100037974414075],
              [-46.64028082461705, -0.009601173859786762, 8.100035298433312],
              [-46.9067804773635, -0.008739957454539683, 8.100032132196525],
              [-47.17768874992534, -0.007778728821586495, 8.100028598267727],
              [-47.45241816245991, -0.006750825370162567, 8.100024819210923],
              [-47.73038123512451, -0.005689584509503269, 8.10002091759011],
              [-48.01099048807647, -0.0046283436488439664, 8.1000170159693],
              [-48.293658441473085, -0.003600440197420037, 8.100013236912492],
              [-48.57779761547164, -0.002639211564466847, 8.100009702983693],
              [-48.86282053022949, -0.0017779951592197711, 8.100006536746909],
              [-49.14813970590395, -0.0010501283909141773, 8.100003860766144],
              [-49.433167662652316, -0.0004889486687854371, 8.1000017976054],
              [-49.717316920631895, -0.00012779340206892106, 8.100000469828684],
              [-50.0, 0.0, 8.100000000000001],
              [-50.368061480138685, 0.0, 8.099999999999998],
              [-50.744392273675345, 0.0, 8.100000000000001],
              [-51.12844109305007, 0.0, 8.1],
              [-51.51965665070303, 0.0, 8.1],
              [-51.917487659074354, 0.0, 8.1],
              [-52.32138283060418, 0.0, 8.099999999999998],
              [-52.73079087773265, 0.0, 8.1],
              [-53.14516051289987, 0.0, 8.1],
              [-53.56394044854603, 0.0, 8.100000000000001],
              [-53.98657939711122, 0.0, 8.100000000000001],
              [-54.41252607103558, 0.0, 8.099999999999998],
              [-54.841229182759264, 0.0, 8.099999999999998],
              [-55.27213744472242, 0.0, 8.099999999999998],
              [-55.70469956936516, 0.0, 8.100000000000001],
              [-56.138364269127614, 0.0, 8.1],
              [-56.57258025644994, 0.0, 8.099999999999998],
              [-57.00679624377226, 0.0, 8.1],
              [-57.44046094353473, 0.0, 8.1],
              [-57.87302306817747, 0.0, 8.1],
              [-58.3039313301406, 0.0, 8.1],
              [-58.73263444186429, 0.0, 8.099999999999998],
              [-59.15858111578868, 0.0, 8.100000000000001],
              [-59.58122006435387, 0.0, 8.1],
              [-60.0, 0.0, 8.1],
              [-60.415908837132804, 0.0, 8.1],
              [-60.830433811638514, 0.0, 8.1],
              [-61.243772618178184, 0.0, 8.1],
              [-61.65612295141281, 0.0, 8.100000000000001],
              [-62.0676825060034, 0.0, 8.100000000000001],
              [-62.47864897661094, 0.0, 8.1],
              [-62.889220057896466, 0.0, 8.1],
              [-63.29959344452097, 0.0, 8.1],
              [-63.7099668311455, 0.0, 8.100000000000001],
              [-64.12053791243103, 0.0, 8.100000000000001],
              [-64.53150438303858, 0.0, 8.1],
              [-64.94306393762915, 0.0, 8.1],
              [-65.35541427086378, 0.0, 8.100000000000001],
              [-65.76875307740345, 0.0, 8.100000000000001],
              [-66.18327805190916, 0.0, 8.1],
              [-66.59918688904196, 0.0, 8.1],
              [-67.01667728346284, 0.0, 8.100000000000001],
              [-67.4359469298328, 0.0, 8.099999999999998],
              [-67.85719352281286, 0.0, 8.1],
              [-68.28061475706403, 0.0, 8.1],
              [-68.70640832724732, 0.0, 8.100000000000001],
              [-69.13477192802375, 0.0, 8.1],
              [-69.5659032540543, 0.0, 8.1],
              [-70.0, 0.0, 8.100000000000001],
              [-70.47908390486513, 0.0, 8.1],
              [-70.96172631362847, 0.0, 8.1],
              [-71.44768999269678, 0.0, 8.099999999999998],
              [-71.93673770847683, 0.0, 8.1],
              [-72.42863222737543, 0.0, 8.1],
              [-72.92313631579935, 0.0, 8.100000000000001],
              [-73.4200127401554, 0.0, 8.1],
              [-73.91902426685034, 0.0, 8.1],
              [-74.41993366229099, 0.0, 8.1],
              [-74.92250369288412, 0.0, 8.099999999999998],
              [-75.42649712503652, 0.0, 8.1],
              [-75.93167672515499, 0.0, 8.1],
              [-76.4378052596463, 0.0, 8.1],
              [-76.94464549491722, 0.0, 8.1],
              [-77.45196019737459, 0.0, 8.1],
              [-77.95951213342518, 0.0, 8.1],
              [-78.46706406947577, 0.0, 8.100000000000001],
              [-78.97437877193312, 0.0, 8.099999999999998],
              [-79.48121900720406, 0.0, 8.100000000000001],
              [-79.98734754169537, 0.0, 8.100000000000001],
              [-80.49252714181384, 0.0, 8.099999999999998],
              [-80.99652057396624, 0.0, 8.1],
              [-81.49909060455934, 0.0, 8.1],
              [-82.0, 0.0, 8.1]
            ],
            "space": "component",
            "fit": [
              [35.0, 3.4545, 0.0],
              [32.0, 4.4292, 0.0],
              [28.0, 5.7289, 0.0],
              [26.375, 6.2152, 0.0],
              [24.75, 6.6238, 0.0],
              [23.125, 6.9633, 0.0],
              [21.5, 7.2423, 0.0],
              [19.875, 7.4695, 0.0],
              [18.25, 7.6536, 0.0],
              [16.625, 7.8031, 0.0],
              [15.0, 7.9266, 0.0],
              [13.375, 8.0279, 0.0],
              [11.75, 8.1071, 0.0],
              [10.125, 8.1665, 0.0],
              [8.5, 8.208, 0.0],
              [6.875, 8.234, 0.0],
              [5.25, 8.2464, 0.0],
              [3.625, 8.2475, 0.0],
              [2.0, 8.2394, 0.0],
              [0.375, 8.2242, 0.0],
              [-1.25, 8.2041, 0.0],
              [-2.875, 8.1812, 0.0],
              [-4.5, 8.1577, 0.0],
              [-6.125, 8.1357, 0.0],
              [-7.75, 8.1173, 0.0],
              [-9.375, 8.1047, 0.0],
              [-11.0, 8.1, 0.0],
              [-12.375, 8.0998, 0.0544],
              [-13.75, 8.0971, 0.2167],
              [-15.125, 8.0855, 0.484],
              [-16.5, 8.0552, 0.8507],
              [-17.875, 7.9936, 1.3089],
              [-19.25, 7.8866, 1.8469],
              [-20.625, 7.7206, 2.45],
              [-22.0, 7.4834, 3.0997],
              [-23.375, 7.1665, 3.7751],
              [-24.75, 6.7659, 4.4534],
              [-26.125, 6.2836, 5.1114],
              [-27.5, 5.7276, 5.7276],
              [-28.875, 5.1114, 6.2836],
              [-30.25, 4.4534, 6.7659],
              [-31.625, 3.7751, 7.1665],
              [-33.0, 3.0997, 7.4834],
              [-34.375, 2.45, 7.7206],
              [-35.75, 1.8469, 7.8866],
              [-37.125, 1.3089, 7.9936],
              [-38.5, 0.8507, 8.0552],
              [-39.875, 0.484, 8.0855],
              [-41.25, 0.2167, 8.0971],
              [-42.625, 0.0544, 8.0998],
              [-44.0, 0.0, 8.1],
              [-50.0, 0.0, 8.1],
              [-60.0, 0.0, 8.1],
              [-70.0, 0.0, 8.1],
              [-82.0, 0.0, 8.1]
            ]
          }
        ],
        "wires_joined": true,
        "counters": {
          "k": 10,
          "w": 9
        },
        "view": {
          "three_d": true,
          "no_plane_chosen": true
        }
      }
    },
    {
      "id": 103,
      "name": "ChanBot",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XY"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          }
        ],
        "curves": [],
        "constraints": [],
        "wires": [
          {
            "id": "w9",
            "pts": [
              [35.0, -3.4545, 0.0],
              [34.87535835008105, -3.494996005188045, 0.0],
              [34.75137107857096, -3.5352792807194757, 0.0],
              [34.627944702839905, -3.575380216545237, 0.0],
              [34.504985740258036, -3.615329202616274, 0.0],
              [34.38240070819552, -3.6551566288835318, 0.0],
              [34.26009612402252, -3.6948928852979543, 0.0],
              [34.137978505109196, -3.734568361810487, 0.0],
              [34.0159543688257, -3.774213448372076, 0.0],
              [33.893930232542225, -3.813858534933665, 0.0],
              [33.771812613628896, -3.8535340114461976, 0.0],
              [33.649508029455895, -3.893270267860621, 0.0],
              [33.526922997393385, -3.933097694127879, 0.0],
              [33.403964034811516, -3.973046680198915, 0.0],
              [33.28053765908046, -4.013147616024677, 0.0],
              [33.15655038757038, -4.053430891556108, 0.0],
              [33.03190873765142, -4.093926896744152, 0.0],
              [32.90651922669376, -4.134666021539757, 0.0],
              [32.78028837206756, -4.175678655893863, 0.0],
              [32.65312269114297, -4.2169951897574185, 0.0],
              [32.52492870129017, -4.2586460130813695, 0.0],
              [32.39561291987931, -4.300661515816657, 0.0],
              [32.26508186428055, -4.343072087914229, 0.0],
              [32.13324205186406, -4.385908119325027, 0.0],
              [32.0, -4.4292, 0.0],
              [31.84285633404956, -4.480324951459237, 0.0],
              [31.681165077180943, -4.5330498534247825, 0.0],
              [31.515433434471337, -4.5871924503755075, 0.0],
              [31.346168610997946, -4.642570486790286, 0.0],
              [31.173877811837936, -4.699001707147989, 0.0],
              [30.999068242068507, -4.756303855927488, 0.0],
              [30.82224710676684, -4.8142946776076565, 0.0],
              [30.643921611010125, -4.872791916667365, 0.0],
              [30.464598959875538, -4.931613317585488, 0.0],
              [30.284786358440286, -4.990576624840896, 0.0],
              [30.104991011781536, -5.049499582912463, 0.0],
              [29.92572012497648, -5.1081999362790595, 0.0],
              [29.74748090310231, -5.166495429419557, 0.0],
              [29.570780551236208, -5.224203806812829, 0.0],
              [29.396126274455355, -5.2811428129377465, 0.0],
              [29.224025277836954, -5.337130192273183, 0.0],
              [29.054984766458176, -5.39198368929801, 0.0],
              [28.88951194539621, -5.4455210484911, 0.0],
              [28.728114019728253, -5.4975600143313255, 0.0],
              [28.57129819453148, -5.5479183312975575, 0.0],
              [28.41957167488309, -5.59641374386867, 0.0],
              [28.27344166586025, -5.642863996523534, 0.0],
              [28.13341537254016, -5.687086833741019, 0.0],
              [28.000000000000004, -5.728900000000001, 0.0],
              [27.91869716950282, -5.754264964721934, 0.0],
              [27.83972380825826, -5.778887085165603, 0.0],
              [27.76292346093935, -5.802807154743785, 0.0],
              [27.688139672219123, -5.826065966869271, 0.0],
              [27.615215986770593, -5.8487043149548406, 0.0],
              [27.543995949266808, -5.87076299241328, 0.0],
              [27.47432310438078, -5.892282792657372, 0.0],
              [27.40604099678553, -5.913304509099903, 0.0],
              [27.338993171154115, -5.933868935153658, 0.0],
              [27.27302317215954, -5.954016864231418, 0.0],
              [27.207974544474844, -5.973789089745971, 0.0],
              [27.143690832773046, -5.993226405110098, 0.0],
              [27.080015581727174, -6.012369603736586, 0.0],
              [27.01679233601027, -6.031259479038216, 0.0],
              [26.95386464029534, -6.0499368244277765, 0.0],
              [26.891076039255427, -6.068442433318048, 0.0],
              [26.82827007756356, -6.0868170991218165, 0.0],
              [26.765290299892758, -6.105101615251868, 0.0],
              [26.70198025091606, -6.123336775120984, 0.0],
              [26.638183475306487, -6.141563372141951, 0.0],
              [26.573743517737064, -6.159822199727551, 0.0],
              [26.508503922880823, -6.17815405129057, 0.0],
              [26.442308235410795, -6.196599720243792, 0.0],
              [26.375, -6.2152, 0.0],
              [26.307486979079908, -6.233706855567328, 0.0],
              [26.239953324767246, -6.252073984053671, 0.0],
              [26.172399534748976, -6.270302867742003, 0.0],
              [26.104826106712064, -6.288394988915292, 0.0],
              [26.037233538343497, -6.306351829856516, 0.0],
              [25.969622327330242, -6.324174872848645, 0.0],
              [25.901992971359274, -6.341865600174648, 0.0],
              [25.834345968117567, -6.359425494117503, 0.0],
              [25.766681815292095, -6.376856036960179, 0.0],
              [25.69900101056982, -6.394158710985648, 0.0],
              [25.631304051637734, -6.411334998476883, 0.0],
              [25.563591436182804, -6.428386381716855, 0.0],
              [25.495863661892002, -6.445314342988539, 0.0],
              [25.4281212264523, -6.462120364574904, 0.0],
              [25.360364627550666, -6.478805928758925, 0.0],
              [25.29259436287409, -6.495372517823574, 0.0],
              [25.22481093010953, -6.511821614051821, 0.0],
              [25.157014826943964, -6.528154699726639, 0.0],
              [25.08920655106437, -6.544373257131002, 0.0],
              [25.02138660015772, -6.560478768547879, 0.0],
              [24.95355547191098, -6.576472716260247, 0.0],
              [24.88571366401113, -6.5923565825510755, 0.0],
              [24.81786167414515, -6.6081318497033354, 0.0],
              [24.750000000000004, -6.623800000000001, 0.0],
              [24.68244008371209, -6.639278345407652, 0.0],
              [24.61486417129846, -6.654629038208396, 0.0],
              [24.54727268416306, -6.6698536850374746, 0.0],
              [24.479666043709855, -6.684953892530124, 0.0],
              [24.41204467134279, -6.699931267321582, 0.0],
              [24.344408988465833, -6.714787416047087, 0.0],
              [24.276759416482935, -6.729523945341876, 0.0],
              [24.20909637679806, -6.744142461841191, 0.0],
              [24.14142029081517, -6.75864457218027, 0.0],
              [24.073731579938205, -6.773031882994347, 0.0],
              [24.00603066557113, -6.787306000918665, 0.0],
              [23.938317969117918, -6.80146853258846, 0.0],
              [23.8705939119825, -6.815521084638972, 0.0],
              [23.802858915568848, -6.829465263705435, 0.0],
              [23.73511340128092, -6.843302676423093, 0.0],
              [23.667357790522665, -6.857034929427181, 0.0],
              [23.59959250469806, -6.87066362935294, 0.0],
              [23.531817965211037, -6.884190382835605, 0.0],
              [23.464034593465577, -6.897616796510416, 0.0],
              [23.396242810865605, -6.9109444770126105, 0.0],
              [23.32844303881512, -6.924175030977429, 0.0],
              [23.260635698718044, -6.937310065040108, 0.0],
              [23.192821211978355, -6.950351185835887, 0.0],
              [23.125, -6.9633, 0.0],
              [23.057400851123845, -6.976101151728534, 0.0],
              [22.989789681081938, -6.9887874103387215, 0.0],
              [22.92216683444681, -7.001360496610794, 0.0],
              [22.854532655790962, -7.013822131324976, 0.0],
              [22.786887489686915, -7.026174035261491, 0.0],
              [22.719231680707196, -7.03841792920057, 0.0],
              [22.651565573424307, -7.050555533922436, 0.0],
              [22.583889512410774, -7.062588570207316, 0.0],
              [22.516203842239108, -7.0745187588354375, 0.0],
              [22.44850890748183, -7.086347820587024, 0.0],
              [22.38080505271146, -7.098077476242305, 0.0],
              [22.31309262250051, -7.109709446581505, 0.0],
              [22.245371961421494, -7.121245452384852, 0.0],
              [22.177643414046933, -7.1326872144325675, 0.0],
              [22.10990732494934, -7.144036453504886, 0.0],
              [22.042164038701237, -7.1552948903820255, 0.0],
              [21.974413899875145, -7.16646424584422, 0.0],
              [21.906657253043566, -7.177546240671688, 0.0],
              [21.838894442779033, -7.1885425956446625, 0.0],
              [21.77112581365405, -7.199455031543366, 0.0],
              [21.70335171024114, -7.210285269148024, 0.0],
              [21.635572477112817, -7.221035029238864, 0.0],
              [21.567788458841594, -7.231706032596114, 0.0],
              [21.5, -7.2423, 0.0],
              [21.432369058980658, -7.252779302407706, 0.0],
              [21.36472941516968, -7.26315744916058, 0.0],
              [21.29708133761595, -7.2734362266731205, 0.0],
              [21.229425095368367, -7.283617421359828, 0.0],
              [21.16176095747582, -7.293702819635206, 0.0],
              [21.09408919298719, -7.30369420791375, 0.0],
              [21.026410070951393, -7.313593372609968, 0.0],
              [20.958723860417294, -7.3234021001383525, 0.0],
              [20.89103083043381, -7.333122176913408, 0.0],
              [20.823331250049808, -7.342755389349632, 0.0],
              [20.7556253883142, -7.352303523861531, 0.0],
              [20.68791351427586, -7.3617683668636, 0.0],
              [20.620195896983695, -7.371151704770341, 0.0],
              [20.552472805486588, -7.380455323996254, 0.0],
              [20.48474450883343, -7.389681010955842, 0.0],
              [20.417011276073122, -7.398830552063602, 0.0],
              [20.349273376254544, -7.4079057337340375, 0.0],
              [20.281531078426596, -7.416908342381646, 0.0],
              [20.21378465163817, -7.425840164420934, 0.0],
              [20.146034364938146, -7.434702986266393, 0.0],
              [20.078280487375427, -7.44349859433253, 0.0],
              [20.0105232879989, -7.452228775033841, 0.0],
              [19.942763035857464, -7.460895314784834, 0.0],
              [19.875000000000004, -7.469500000000001, 0.0],
              [19.807344395185837, -7.478016298059374, 0.0],
              [19.739682740540832, -7.486445975300786, 0.0],
              [19.672015235802576, -7.494790818380528, 0.0],
              [19.604342080708637, -7.503052613954889, 0.0],
              [19.536663474996587, -7.511233148680165, 0.0],
              [19.468979618403996, -7.51933420921264, 0.0],
              [19.401290710668448, -7.527357582208607, 0.0],
              [19.33359695152751, -7.5353050543243585, 0.0],
              [19.265898540718755, -7.5431784122161805, 0.0],
              [19.19819567797976, -7.5509794425403705, 0.0],
              [19.1304885630481, -7.558709931953214, 0.0],
              [19.06277739566135, -7.566371667111003, 0.0],
              [18.995062375557083, -7.5739664346700275, 0.0],
              [18.92734370247286, -7.581496021286579, 0.0],
              [18.859621576146274, -7.588962213616949, 0.0],
              [18.791896196314887, -7.596366798317424, 0.0],
              [18.724167762716284, -7.603711562044301, 0.0],
              [18.65643647508803, -7.610998291453866, 0.0],
              [18.588702533167698, -7.61822877320241, 0.0],
              [18.520966136692863, -7.625404793946224, 0.0],
              [18.453227485401108, -7.6325281403416, 0.0],
              [18.38548677902999, -7.639600599044827, 0.0],
              [18.3177442173171, -7.646623956712197, 0.0],
              [18.25, -7.653600000000001, 0.0],
              [18.182326151624746, -7.6605085871390655, 0.0],
              [18.114648238031865, -7.667344636690685, 0.0],
              [18.04696640465666, -7.6741099837748195, 0.0],
              [17.979280796934454, -7.680806463511422, 0.0],
              [17.91159156030056, -7.687435911020461, 0.0],
              [17.84389884019028, -7.6940001614218865, 0.0],
              [17.776202782038933, -7.700501049835663, 0.0],
              [17.708503531281828, -7.706940411381748, 0.0],
              [17.64080123335428, -7.713320081180102, 0.0],
              [17.5730960336916, -7.7196418943506835, 0.0],
              [17.505388077729094, -7.7259076860134535, 0.0],
              [17.43767751090209, -7.73211929128837, 0.0],
              [17.369964478645883, -7.738278545295392, 0.0],
              [17.3022491263958, -7.744387283154481, 0.0],
              [17.234531599587136, -7.750447339985592, 0.0],
              [17.166812043655217, -7.756460550908688, 0.0],
              [17.099090604035354, -7.7624287510437275, 0.0],
              [17.031367426162852, -7.768353775510669, 0.0],
              [16.96364265547303, -7.774237459429473, 0.0],
              [16.895916437401194, -7.780081637920098, 0.0],
              [16.828188917382665, -7.785888146102504, 0.0],
              [16.760460240852748, -7.791658819096651, 0.0],
              [16.692730553246758, -7.797395492022497, 0.0],
              [16.625, -7.803099999999999, 0.0],
              [16.55731303472506, -7.808759660762113, 0.0],
              [16.489623703514265, -7.814368698342113, 0.0],
              [16.421932075619054, -7.819927923085836, 0.0],
              [16.354238220290853, -7.825438145339122, 0.0],
              [16.28654220678109, -7.830900175447805, 0.0],
              [16.218844104341198, -7.83631482375772, 0.0],
              [16.151143982222607, -7.841682900614704, 0.0],
              [16.083441909676733, -7.84700521636459, 0.0],
              [16.01573795595502, -7.852282581353219, 0.0],
              [15.9480321903089, -7.8575158059264245, 0.0],
              [15.880324681989784, -7.862705700430039, 0.0],
              [15.81261550024912, -7.867853075209907, 0.0],
              [15.744904714338324, -7.872958740611855, 0.0],
              [15.677192393508836, -7.878023506981728, 0.0],
              [15.609478607012074, -7.883048184665356, 0.0],
              [15.541763424099475, -7.888033584008577, 0.0],
              [15.47404691402247, -7.892980515357227, 0.0],
              [15.406329146032478, -7.897889789057139, 0.0],
              [15.338610189380935, -7.902762215454154, 0.0],
              [15.270890113319279, -7.9075986048941065, 0.0],
              [15.203168987098925, -7.91239976772283, 0.0],
              [15.135446879971308, -7.917166514286163, 0.0],
              [15.067723861187858, -7.921899654929942, 0.0],
              [15.0, -7.9266, 0.0],
              [14.932306788503121, -7.931262747529133, 0.0],
              [14.864612020622515, -7.935886968421953, 0.0],
              [14.796915729282007, -7.940472676221406, 0.0],
              [14.729217947405436, -7.945019884470438, 0.0],
              [14.661518707916633, -7.949528606711998, 0.0],
              [14.593818043739423, -7.953998856489025, 0.0],
              [14.526115987797635, -7.958430647344473, 0.0],
              [14.458412573015114, -7.962823992821287, 0.0],
              [14.390707832315679, -7.96717890646241, 0.0],
              [14.323001798623164, -7.971495401810788, 0.0],
              [14.255294504861403, -7.975773492409374, 0.0],
              [14.187585983954218, -7.980013191801104, 0.0],
              [14.119876268825454, -7.984214513528935, 0.0],
              [14.052165392398928, -7.988377471135804, 0.0],
              [13.984453387598482, -7.992502078164663, 0.0],
              [13.916740287347942, -7.996588348158455, 0.0],
              [13.849026124571141, -8.00063629466013, 0.0],
              [13.781310932191907, -8.004645931212634, 0.0],
              [13.713594743134076, -8.008617271358908, 0.0],
              [13.645877590321474, -8.012550328641902, 0.0],
              [13.578159506677935, -8.016445116604558, 0.0],
              [13.510440525127288, -8.020301648789834, 0.0],
              [13.442720678593364, -8.024119938740665, 0.0],
              [13.375, -8.027899999999999, 0.0],
              [13.307303718437975, -8.031638499590787, 0.0],
              [13.239606086474957, -8.035335255337378, 0.0],
              [13.171907145350167, -8.03899075998227, 0.0],
              [13.104206936302806, -8.042605506267963, 0.0],
              [13.036505500572083, -8.046179986936954, 0.0],
              [12.968802879397218, -8.049714694731747, 0.0],
              [12.901099114017413, -8.053210122394841, 0.0],
              [12.833394245671876, -8.056666762668737, 0.0],
              [12.765688315599828, -8.060085108295935, 0.0],
              [12.697981365040473, -8.063465652018934, 0.0],
              [12.630273435233018, -8.066808886580233, 0.0],
              [12.562564567416679, -8.070115304722332, 0.0],
              [12.494854802830663, -8.073385399187735, 0.0],
              [12.42714418271418, -8.076619662718933, 0.0],
              [12.359432748306443, -8.079818588058439, 0.0],
              [12.291720540846658, -8.08298266794874, 0.0],
              [12.224007601574042, -8.086112395132345, 0.0],
              [12.156293971727798, -8.089208262351754, 0.0],
              [12.088579692547144, -8.09227076234946, 0.0],
              [12.02086480527128, -8.095300387867967, 0.0],
              [11.953149351139425, -8.098297631649771, 0.0],
              [11.885433371390787, -8.101262986437382, 0.0],
              [11.817716907264577, -8.10419694497329, 0.0],
              [11.75, -8.107100000000003, 0.0],
              [11.682299958632353, -8.109968285285122, 0.0],
              [11.614598967580985, -8.112799376036213, 0.0],
              [11.546897058024523, -8.115593680773308, 0.0],
              [11.479194261141583, -8.118351608016445, 0.0],
              [11.41149060811079, -8.121073566285654, 0.0],
              [11.343786130110768, -8.123759964100971, 0.0],
              [11.276080858320134, -8.126411209982427, 0.0],
              [11.20837482391751, -8.129027712450064, 0.0],
              [11.140668058081515, -8.131609880023905, 0.0],
              [11.072960591990778, -8.134158121223994, 0.0],
              [11.005252456823913, -8.13667284457036, 0.0],
              [10.937543683759543, -8.13915445858304, 0.0],
              [10.869834303976294, -8.141603371782063, 0.0],
              [10.802124348652779, -8.14401999268747, 0.0],
              [10.73441384896763, -8.14640472981929, 0.0],
              [10.666702836099459, -8.14875799169756, 0.0],
              [10.598991341226892, -8.151080186842316, 0.0],
              [10.53127939552855, -8.153371723773587, 0.0],
              [10.463567030183052, -8.15563301101141, 0.0],
              [10.39585427636902, -8.157864457075819, 0.0],
              [10.328141165265077, -8.160066470486848, 0.0],
              [10.260427728049846, -8.162239459764532, 0.0],
              [10.192713995901947, -8.164383833428904, 0.0],
              [10.125, -8.1665, 0.0],
              [10.057297110796467, -8.168584323744405, 0.0],
              [9.989593562572846, -8.170633960522668, 0.0],
              [9.92188938064061, -8.17264942902688, 0.0],
              [9.854184590311242, -8.17463124794913, 0.0],
              [9.786479216896211, -8.17657993598151, 0.0],
              [9.718773285707002, -8.178496011816105, 0.0],
              [9.651066822055085, -8.180379994145007, 0.0],
              [9.583359851251945, -8.182232401660304, 0.0],
              [9.515652398609053, -8.184053753054089, 0.0],
              [9.447944489437887, -8.185844567018446, 0.0],
              [9.380236149049924, -8.18760536224547, 0.0],
              [9.312527402756642, -8.189336657427248, 0.0],
              [9.244818275869516, -8.191038971255871, 0.0],
              [9.177108793700025, -8.192712822423424, 0.0],
              [9.10939898155965, -8.194358729622005, 0.0],
              [9.041688864759863, -8.195977211543692, 0.0],
              [8.97397846861214, -8.197568786880584, 0.0],
              [8.90626781842796, -8.199133974324768, 0.0],
              [8.8385569395188, -8.200673292568332, 0.0],
              [8.770845857196138, -8.202187260303367, 0.0],
              [8.703134596771449, -8.203676396221962, 0.0],
              [8.635423183556211, -8.205141219016205, 0.0],
              [8.567711642861905, -8.20658224737819, 0.0],
              [8.5, -8.208, 0.0],
              [8.43229481153454, -8.209391121034413, 0.0],
              [8.364589221433548, -8.210752461512875, 0.0],
              [8.296883247174588, -8.212084432763767, 0.0],
              [8.229176906235216, -8.213387446115446, 0.0],
              [8.16147021609299, -8.21466191289628, 0.0],
              [8.093763194225467, -8.215908244434644, 0.0],
              [8.026055858110205, -8.217126852058891, 0.0],
              [7.958348225224759, -8.2183181470974, 0.0],
              [7.890640313046689, -8.219482540878529, 0.0],
              [7.822932139053556, -8.220620444730656, 0.0],
              [7.755223720722912, -8.22173226998214, 0.0],
              [7.687515075532316, -8.222818427961345, 0.0],
              [7.619806220959327, -8.223879329996647, 0.0],
              [7.552097174481505, -8.224915387416406, 0.0],
              [7.4843879535764035, -8.225927011548992, 0.0],
              [7.416678575721582, -8.226914613722771, 0.0],
              [7.348969058394598, -8.227878605266111, 0.0],
              [7.2812594190730096, -8.228819397507378, 0.0],
              [7.21354967523437, -8.229737401774937, 0.0],
              [7.145839844356244, -8.230633029397161, 0.0],
              [7.078129943916188, -8.23150669170241, 0.0],
              [7.010419991391755, -8.232358800019053, 0.0],
              [6.9427100042605066, -8.233189765675462, 0.0],
              [6.874999999999999, -8.233999999999998, 0.0],
              [6.807293223137606, -8.234786250136978, 0.0],
              [6.739586220442273, -8.23554540061707, 0.0],
              [6.671879004253226, -8.2362779502061, 0.0],
              [6.604171586909688, -8.236984397669875, 0.0],
              [6.536463980750881, -8.237665241774218, 0.0],
              [6.468756198116031, -8.238320981284945, 0.0],
              [6.401048251344361, -8.238952114967873, 0.0],
              [6.333340152775092, -8.239559141588812, 0.0],
              [6.26563191474745, -8.240142559913584, 0.0],
              [6.197923549600658, -8.240702868708002, 0.0],
              [6.130215069673938, -8.241240566737888, 0.0],
              [6.062506487306516, -8.24175615276905, 0.0],
              [5.994797814837616, -8.242250125567312, 0.0],
              [5.927089064606458, -8.242722983898481, 0.0],
              [5.859380248952269, -8.243175226528386, 0.0],
              [5.791671380214271, -8.243607352222831, 0.0],
              [5.7239624707316885, -8.24401985974764, 0.0],
              [5.656253532843744, -8.244413247868627, 0.0],
              [5.58854457888966, -8.244788015351611, 0.0],
              [5.520835621208664, -8.245144660962403, 0.0],
              [5.453126672139975, -8.24548368346682, 0.0],
              [5.385417744022819, -8.24580558163068, 0.0],
              [5.3177088491964195, -8.246110854219804, 0.0],
              [5.25, -8.246399999999998, 0.0],
              [5.182292107451057, -8.246669688958335, 0.0],
              [5.114584123457758, -8.246916570487883, 0.0],
              [5.0468760552630965, -8.24714110027805, 0.0],
              [4.979167910110062, -8.24734373401823, 0.0],
              [4.911459695241651, -8.247524927397826, 0.0],
              [4.843751417900852, -8.247685136106233, 0.0],
              [4.7760430853306595, -8.247824815832853, 0.0],
              [4.708334704774067, -8.247944422267087, 0.0],
              [4.6406262834740675, -8.24804441109833, 0.0],
              [4.57291782867365, -8.248125238015987, 0.0],
              [4.5052093476158115, -8.248187358709455, 0.0],
              [4.43750084754354, -8.248231228868132, 0.0],
              [4.369792335699831, -8.248257304181417, 0.0],
              [4.302083819327677, -8.24826604033871, 0.0],
              [4.234375305670071, -8.248257893029413, 0.0],
              [4.166666801970003, -8.248233317942923, 0.0],
              [4.098958315470468, -8.248192770768641, 0.0],
              [4.031249853414458, -8.248136707195965, 0.0],
              [3.9635414230449655, -8.248065582914295, 0.0],
              [3.8958330316049827, -8.247979853613026, 0.0],
              [3.828124686337502, -8.247879974981565, 0.0],
              [3.760416394485516, -8.247766402709308, 0.0],
              [3.6927081632920173, -8.247639592485651, 0.0],
              [3.625, -8.2475, 0.0],
              [3.5572914559295237, -8.24734443401441, 0.0],
              [3.489582905451023, -8.247169705143234, 0.0],
              [3.421874351937178, -8.2469762691869, 0.0],
              [3.3541657987606714, -8.246764581945847, 0.0],
              [3.286457249294182, -8.246535099220502, 0.0],
              [3.218748706910393, -8.246288276811306, 0.0],
              [3.1510401749819827, -8.246024570518683, 0.0],
              [3.083331656881633, -8.245744436143072, 0.0],
              [3.015623155982027, -8.245448329484907, 0.0],
              [2.9479146756558423, -8.245136706344613, 0.0],
              [2.8802062192757614, -8.244810022522632, 0.0],
              [2.8124977902144668, -8.244468733819389, 0.0],
              [2.744789391844637, -8.244113296035326, 0.0],
              [2.6770810275389536, -8.243744164970867, 0.0],
              [2.609372700670099, -8.243361796426452, 0.0],
              [2.5416644146107514, -8.24296664620251, 0.0],
              [2.473956172733594, -8.242559170099476, 0.0],
              [2.406247978411307, -8.242139823917778, 0.0],
              [2.3385398350165723, -8.24170906345786, 0.0],
              [2.2708317459220693, -8.241267344520141, 0.0],
              [2.203123714500479, -8.240815122905067, 0.0],
              [2.1354157441244843, -8.24035285441306, 0.0],
              [2.067707838166764, -8.239880994844562, 0.0],
              [2.0, -8.2394, 0.0],
              [1.93229115759275, -8.238906588317825, 0.0],
              [1.8645823576108764, -8.238397507903946, 0.0],
              [1.7968736003055512, -8.237873236253588, 0.0],
              [1.729164885927944, -8.23733425086196, 0.0],
              [1.6614562147292267, -8.23678102922429, 0.0],
              [1.5937475869605693, -8.236214048835791, 0.0],
              [1.5260390028731439, -8.23563378719168, 0.0],
              [1.4583304627181213, -8.235040721787183, 0.0],
              [1.3906219667466717, -8.234435330117508, 0.0],
              [1.3229135152099665, -8.233818089677879, 0.0],
              [1.2552051083591766, -8.233189477963512, 0.0],
              [1.1874967464454735, -8.232549972469627, 0.0],
              [1.1197884297200278, -8.231900050691443, 0.0],
              [1.0520801584340096, -8.231240190124176, 0.0],
              [0.9843719328385916, -8.230570868263044, 0.0],
              [0.9166637531849429, -8.229892562603267, 0.0],
              [0.8489556197242358, -8.229205750640062, 0.0],
              [0.7812475327076411, -8.22851090986865, 0.0],
              [0.713539492386329, -8.227808517784247, 0.0],
              [0.6458314990114711, -8.22709905188207, 0.0],
              [0.578123552834239, -8.226382989657337, 0.0],
              [0.5104156541058017, -8.225660808605271, 0.0],
              [0.4427078030773316, -8.224932986221084, 0.0],
              [0.375, -8.2242, 0.0],
              [0.30729114215907416, -8.223458578674421, 0.0],
              [0.23958234279966095, -8.22270546055913, 0.0],
              [0.17187360016646624, -8.221941101398082, 0.0],
              [0.10416491250419638, -8.221165956935238, 0.0],
              [0.03645627805755683, -8.22038048291456, 0.0],
              [-0.03125230492874667, -8.219585135080006, 0.0],
              [-0.09896083821000776, -8.218780369175537, 0.0],
              [-0.16666932354152103, -8.217966640945113, 0.0],
              [-0.2343777626785805, -8.217144406132697, 0.0],
              [-0.3020861573764799, -8.216314120482247, 0.0],
              [-0.3697945093905137, -8.21547623973772, 0.0],
              [-0.4375028204759759, -8.214631219643078, 0.0],
              [-0.5052110923881606, -8.213779515942285, 0.0],
              [-0.5729193268823618, -8.212921584379295, 0.0],
              [-0.6406275257138745, -8.212057880698074, 0.0],
              [-0.7083356906379915, -8.21118886064258, 0.0],
              [-0.7760438234100077, -8.210314979956774, 0.0],
              [-0.8437519257852174, -8.209436694384612, 0.0],
              [-0.9114599995189141, -8.208554459670058, 0.0],
              [-0.9791680463663919, -8.20766873155707, 0.0],
              [-1.046876068082945, -8.206779965789611, 0.0],
              [-1.1145840664238686, -8.20588861811164, 0.0],
              [-1.1822920431444546, -8.204995144267116, 0.0],
              [-1.25, -8.2041, 0.0],
              [-1.317708691246655, -8.20319990183071, 0.0],
              [-1.3854173287118132, -8.202291601134903, 0.0],
              [-1.453125915485284, -8.201375575310497, 0.0],
              [-1.5208344546568764, -8.200452301755409, 0.0],
              [-1.5885429493163992, -8.199522257867551, 0.0],
              [-1.6562514025536608, -8.198585921044844, 0.0],
              [-1.723959817458471, -8.197643768685197, 0.0],
              [-1.791668197120638, -8.196696278186531, 0.0],
              [-1.859376544629972, -8.195743926946758, 0.0],
              [-1.9270848630762805, -8.194787192363794, 0.0],
              [-1.994793155549373, -8.193826551835556, 0.0],
              [-2.062501425139059, -8.19286248275996, 0.0],
              [-2.130209674935146, -8.191895462534918, 0.0],
              [-2.197917908027445, -8.190925968558348, 0.0],
              [-2.265626127505764, -8.189954478228167, 0.0],
              [-2.3333343364599113, -8.188981468942284, 0.0],
              [-2.401042537979696, -8.188007418098623, 0.0],
              [-2.4687507351549276, -8.187032803095097, 0.0],
              [-2.5364589310754146, -8.186058101329616, 0.0],
              [-2.604167128830967, -8.185083790200103, 0.0],
              [-2.6718753315113926, -8.184110347104468, 0.0],
              [-2.7395835422065007, -8.18313824944063, 0.0],
              [-2.8072917640061, -8.182167974606502, 0.0],
              [-2.875, -8.1812, 0.0],
              [-2.94270840653348, -8.180231064512894, 0.0],
              [-3.0104167831799633, -8.179257897657365, 0.0],
              [-3.0781251331469632, -8.178280955119867, 0.0],
              [-3.1458334596419912, -8.177300692586842, 0.0],
              [-3.2135417658725647, -8.176317565744746, 0.0],
              [-3.281250055046196, -8.175332030280028, 0.0],
              [-3.3489583303703965, -8.174344541879137, 0.0],
              [-3.4166665950526833, -8.173355556228525, 0.0],
              [-3.4843748523005686, -8.172365529014645, 0.0],
              [-3.5520831053215653, -8.171374915923941, 0.0],
              [-3.619791357323188, -8.170384172642866, 0.0],
              [-3.6874996115129517, -8.169393754857873, 0.0],
              [-3.755207871098368, -8.168404118255406, 0.0],
              [-3.822916139286953, -8.167415718521921, 0.0],
              [-3.890624419286217, -8.166429011343865, 0.0],
              [-3.958332714303676, -8.16544445240769, 0.0],
              [-4.026041027546842, -8.164462497399846, 0.0],
              [-4.0937493622232335, -8.16348360200678, 0.0],
              [-4.1614577215403585, -8.162508221914948, 0.0],
              [-4.229166108705733, -8.161536812810793, 0.0],
              [-4.296874526926871, -8.160569830380775, 0.0],
              [-4.364582979411287, -8.159607730311336, 0.0],
              [-4.432291469366492, -8.158650968288926, 0.0],
              [-4.5, -8.1577, 0.0],
              [-4.567708113862296, -8.15675164164243, 0.0],
              [-4.635416227911793, -8.155802697184573, 0.0],
              [-4.7031243447253885, -8.154853622339997, 0.0],
              [-4.770832466879977, -8.153904872822267, 0.0],
              [-4.838540596952457, -8.152956904344958, 0.0],
              [-4.906248737519721, -8.152010172621628, 0.0],
              [-4.973956891158666, -8.151065133365849, 0.0],
              [-5.0416650604461895, -8.150122242291193, 0.0],
              [-5.1093732479591845, -8.14918195511122, 0.0],
              [-5.17708145627455, -8.148244727539502, 0.0],
              [-5.2447896879691775, -8.147311015289608, 0.0],
              [-5.312497945619967, -8.146381274075104, 0.0],
              [-5.380206231803813, -8.145455959609553, 0.0],
              [-5.447914549097607, -8.144535527606525, 0.0],
              [-5.515622900078252, -8.143620433779596, 0.0],
              [-5.58333128732264, -8.142711133842322, 0.0],
              [-5.651039713407667, -8.141808083508277, 0.0],
              [-5.71874818091023, -8.140911738491026, 0.0],
              [-5.786456692407222, -8.140022554504139, 0.0],
              [-5.854165250475541, -8.139140987261179, 0.0],
              [-5.921873857692083, -8.13826749247572, 0.0],
              [-5.9895825166337415, -8.137402525861322, 0.0],
              [-6.057291229877417, -8.136546543131564, 0.0],
              [-6.125, -8.1357, 0.0],
              [-6.192707882279421, -8.13485963458943, 0.0],
              [-6.260415795365709, -8.13402217634919, 0.0],
              [-6.328123740406396, -8.133188102745109, 0.0],
              [-6.39583171854901, -8.13235789124302, 0.0],
              [-6.463539730941077, -8.131532019308752, 0.0],
              [-6.531247778730128, -8.130710964408138, 0.0],
              [-6.598955863063691, -8.129895204007012, 0.0],
              [-6.6666639850892935, -8.129085215571202, 0.0],
              [-6.7343721459544685, -8.12828147656654, 0.0],
              [-6.802080346806742, -8.127484464458863, 0.0],
              [-6.869788588793639, -8.126694656713996, 0.0],
              [-6.937496873062695, -8.12591253079777, 0.0],
              [-7.005205200761436, -8.125138564176021, 0.0],
              [-7.07291357303739, -8.124373234314582, 0.0],
              [-7.140621991038086, -8.123617018679278, 0.0],
              [-7.208330455911052, -8.122870394735944, 0.0],
              [-7.27603896880382, -8.122133839950417, 0.0],
              [-7.343747530863914, -8.121407831788517, 0.0],
              [-7.411456143238869, -8.120692847716086, 0.0],
              [-7.479164807076209, -8.11998936519895, 0.0],
              [-7.546873523523462, -8.119297861702941, 0.0],
              [-7.6145822937281595, -8.11861881469389, 0.0],
              [-7.68229111883783, -8.117952701637636, 0.0],
              [-7.75, -8.1173, 0.0],
              [-7.817707786642137, -8.116657461371767, 0.0],
              [-7.8854156313782395, -8.11602180091841, 0.0],
              [-7.953123532768912, -8.115393474445673, 0.0],
              [-8.02083148937475, -8.114772937759284, 0.0],
              [-8.088539499756356, -8.114160646664986, 0.0],
              [-8.15624756247433, -8.113557056968514, 0.0],
              [-8.223955676089268, -8.112962624475603, 0.0],
              [-8.291663839161771, -8.11237780499199, 0.0],
              [-8.359372050252443, -8.111803054323417, 0.0],
              [-8.427080307921877, -8.111238828275612, 0.0],
              [-8.494788610730671, -8.110685582654316, 0.0],
              [-8.562496957239436, -8.110143773265268, 0.0],
              [-8.63020534600876, -8.109613855914201, 0.0],
              [-8.69791377559925, -8.109096286406857, 0.0],
              [-8.7656222445715, -8.108591520548963, 0.0],
              [-8.83333075148611, -8.108100014146263, 0.0],
              [-8.90103929490369, -8.107622223004496, 0.0],
              [-8.968747873384824, -8.107158602929388, 0.0],
              [-9.03645648549012, -8.106709609726687, 0.0],
              [-9.104165129780178, -8.106275699202126, 0.0],
              [-9.171873804815595, -8.10585732716144, 0.0],
              [-9.23958250915697, -8.105454949410362, 0.0],
              [-9.307291241364906, -8.10506902175464, 0.0],
              [-9.375, -8.1047, 0.0],
              [-9.442821261208566, -8.10434913298271, 0.000051220938506796604],
              [-9.510849541581496, -8.104016888909719, 0.00019597576472165658],
              [-9.579055272167025, -8.103702566632695, 0.00042090249468628403],
              [-9.647408884013391, -8.103405465003316, 0.0007126391444423862],
              [-9.71588080816883, -8.10312488287326, 0.0010578237300316675],
              [-9.784441475681579, -8.102860119094196, 0.0014430942674958328],
              [-9.853061317599867, -8.1026104725178, 0.0018550887728765876],
              [-9.921710764971941, -8.102375241995745, 0.002280445262215638],
              [-9.99036024884603, -8.10215372637971, 0.0027058017515546855],
              [-10.058980200270373, -8.101945224521366, 0.0031177962569354407],
              [-10.127541050293205, -8.101749035272391, 0.003503066794399608],
              [-10.196013229962764, -8.101564457484455, 0.0038482513799888876],
              [-10.264367170327283, -8.101390790009235, 0.004139988029744988],
              [-10.332573302435001, -8.101227331698405, 0.004364914759709618],
              [-10.40060205733415, -8.101073381403644, 0.004509669585924477],
              [-10.468423866072971, -8.10092823797662, 0.004560890524431274],
              [-10.5360091596997, -8.10079120026901, 0.004505215591271712],
              [-10.603328369262568, -8.100661567132486, 0.0043292828024874995],
              [-10.67035192580982, -8.100538637418731, 0.004019730174120337],
              [-10.737050260389681, -8.100421709979411, 0.0035631957222119347],
              [-10.803393804050394, -8.100310083666201, 0.0029463174628039904],
              [-10.869352987840193, -8.10020305733078, 0.002155733411938213],
              [-10.934898242807318, -8.100099929824824, 0.0011780815856563254],
              [-11.0, -8.1, 0.0],
              [-11.059502461922555, -8.09991808906817, -0.001179842976992527],
              [-11.118635782351568, -8.099852827545206, -0.00236650762021169],
              [-11.177424083799917, -8.099802817518809, -0.0035719509398717403],
              [-11.235891488780487, -8.099766661076691, -0.004808129946186917],
              [-11.29406211980616, -8.099742960306553, -0.006087001649371456],
              [-11.351960099389826, -8.099730317296109, -0.007420523059639609],
              [-11.409609550044364, -8.099727334133055, -0.008820651187205618],
              [-11.467034594282659, -8.099732612905106, -0.010299343042283712],
              [-11.524259354617596, -8.099744755699962, -0.011868555635088148],
              [-11.581307953562064, -8.099762364605334, -0.01354024597583317],
              [-11.638204513628938, -8.099784041708928, -0.015326371074733005],
              [-11.694973157331113, -8.099808389098445, -0.017238887942001912],
              [-11.75163800718146, -8.099834008861597, -0.019289753587854123],
              [-11.808223185692874, -8.099859503086085, -0.02149092502250389],
              [-11.864752815378235, -8.099883473859622, -0.02385435925616542],
              [-11.921251018750427, -8.09990452326991, -0.02639201329905301],
              [-11.977741918322334, -8.099921253404652, -0.029115844161380872],
              [-12.034249636606841, -8.099932266351562, -0.032037808853363256],
              [-12.090798296116837, -8.09993616419834, -0.0351698643852144],
              [-12.147412019365195, -8.099931549032696, -0.038523967767148545],
              [-12.204114928864806, -8.09991702294233, -0.042112076009379905],
              [-12.260931147128554, -8.099891188014956, -0.0459461461221228],
              [-12.317884796669324, -8.099852646338277, -0.0500381351155914],
              [-12.375, -8.0998, -0.0544],
              [-12.432379286938573, -8.099742721365526, -0.05901223890505455],
              [-12.489756903186084, -8.099690672626306, -0.0638190222774773],
              [-12.547132037588481, -8.099642485816002, -0.06881931849339723],
              [-12.60450387899172, -8.099596792968281, -0.07401209592894328],
              [-12.661871616241752, -8.099552226116806, -0.07939632296024451],
              [-12.719234438184532, -8.099507417295246, -0.08497096796342987],
              [-12.776591533666009, -8.099460998537262, -0.09073499931462839],
              [-12.83394209153214, -8.099411601876522, -0.09668738538996902],
              [-12.891285300628873, -8.099357859346686, -0.1028270945655807],
              [-12.948620349802162, -8.099298402981422, -0.10915309521759252],
              [-13.00594642789796, -8.099231864814392, -0.11566435572213338],
              [-13.063262723762218, -8.099156876879265, -0.12235984445533235],
              [-13.12056842624089, -8.099072071209703, -0.1292385297933183],
              [-13.177862724179928, -8.098976079839371, -0.13629938011222034],
              [-13.235144806425286, -8.098867534801936, -0.14354136378816737],
              [-13.292413861822915, -8.09874506813106, -0.15096344919728844],
              [-13.349669079218764, -8.098607311860409, -0.1585646047157125],
              [-13.406909647458795, -8.09845289802365, -0.16634379871956856],
              [-13.464134755388947, -8.098280458654441, -0.1742999995849856],
              [-13.521343591855189, -8.098088625786456, -0.18243217568809267],
              [-13.578535345703461, -8.097876031453353, -0.19073929540501855],
              [-13.635709205779717, -8.0976413076888, -0.1992203271118925],
              [-13.692864360929914, -8.097383086526461, -0.20787423918484324],
              [-13.750000000000002, -8.097100000000001, -0.21670000000000003],
              [-13.807455039222031, -8.096802441345668, -0.225760911414281],
              [-13.864900403916977, -8.096503806640365, -0.23501554403223318],
              [-13.922335476114549, -8.096202039756509, -0.24446210490615092],
              [-13.979759637844467, -8.095895084566514, -0.25409880108832866],
              [-14.03717227113645, -8.095580884942803, -0.26392383963106103],
              [-14.09457275802021, -8.095257384757787, -0.27393542758664235],
              [-14.15196048052547, -8.094922527883885, -0.2841317720073673],
              [-14.209334820681942, -8.094574258193514, -0.29451107994553005],
              [-14.26669516051935, -8.09421051955909, -0.30507155845342543],
              [-14.324040882067408, -8.093829255853032, -0.31581141458334777],
              [-14.381371367355827, -8.093428410947755, -0.32672885538759155],
              [-14.438685998414332, -8.093005928715678, -0.33782208791845114],
              [-14.49598415727264, -8.092559753029215, -0.3490893192282213],
              [-14.553265225960466, -8.092087827760786, -0.36052875636919623],
              [-14.610528586507524, -8.091588096782806, -0.37213860639367047],
              [-14.667773620943535, -8.09105850396769, -0.38391707635393857],
              [-14.72499971129822, -8.09049699318786, -0.3958623733022951],
              [-14.782206239601289, -8.08990150831573, -0.4079727042910344],
              [-14.839392587882461, -8.089269993223716, -0.42024627637245104],
              [-14.896558138171459, -8.088600391784237, -0.4326812965988393],
              [-14.953702272497994, -8.08789064786971, -0.4452759720224939],
              [-15.010824372891783, -8.087138705352547, -0.45802850969570913],
              [-15.067923821382548, -8.086342508105172, -0.47093711667077987],
              [-15.125, -8.0855, -0.484],
              [-15.182514561758286, -8.084620368794177, -0.49733876701912244],
              [-15.240012657912212, -8.083726369119288, -0.5108635819222624],
              [-15.29749389074666, -8.082815420365844, -0.5245720832348902],
              [-15.354957862546515, -8.081884941924361, -0.5384619094824765],
              [-15.41240417559666, -8.080932353185354, -0.5525306991904918],
              [-15.469832432181976, -8.079955073539338, -0.5667760908844063],
              [-15.527242234587355, -8.078950522376832, -0.5811957230896908],
              [-15.584633185097669, -8.077916119088345, -0.5957872343318154],
              [-15.642004885997812, -8.076849283064398, -0.6105482631362511],
              [-15.699356939572667, -8.075747433695502, -0.6254764480284678],
              [-15.756688948107112, -8.074607990372177, -0.6405694275339364],
              [-15.814000513886032, -8.073428372484932, -0.655824840178127],
              [-15.871291239194314, -8.072205999424284, -0.6712403244865104],
              [-15.928560726316842, -8.07093829058075, -0.686813518984557],
              [-15.985808577538497, -8.069622665344848, -0.7025420621977372],
              [-16.04303439514416, -8.068256543107085, -0.7184235926515214],
              [-16.10023778141873, -8.066837343257985, -0.7344557488713804],
              [-16.157418338647073, -8.065362485188057, -0.7506361693827842],
              [-16.21457566911408, -8.063829388287816, -0.7669624927112034],
              [-16.271709375104635, -8.062235471947785, -0.783432357382109],
              [-16.328819058903616, -8.06057815555847, -0.8000434019209709],
              [-16.38590432279592, -8.058854858510392, -0.8167932648532598],
              [-16.442964769066418, -8.057063000194061, -0.8336795847044459],
              [-16.5, -8.0552, -0.8507],
              [-16.55755510069376, -8.05326617919984, -0.8680382962724195],
              [-16.615088313362786, -8.05129791653024, -0.8855520237263941],
              [-16.67259949901407, -8.049292404508572, -0.903238050881367],
              [-16.730088518654625, -8.047246835652215, -0.9210932462567811],
              [-16.787555233291457, -8.045158402478544, -0.9391144783720797],
              [-16.84499950393156, -8.043024297504937, -0.9572986157467057],
              [-16.90242119158195, -8.04084171324877, -0.9756425269001022],
              [-16.959820157249634, -8.03860784222742, -0.9941430803517118],
              [-17.017196261941606, -8.03631987695826, -1.0127971446209783],
              [-17.074549366664876, -8.03397500995867, -1.0316015882273437],
              [-17.131879332426458, -8.031570433746026, -1.0505532796902521],
              [-17.189186020233343, -8.029103340837706, -1.0696490875291458],
              [-17.246469291092545, -8.026570923751082, -1.088885880263468],
              [-17.303729006011068, -8.023970375003534, -1.1082605264126615],
              [-17.36096502599591, -8.021298887112437, -1.1277698944961696],
              [-17.41817721205409, -8.018553652595168, -1.1474108530334357],
              [-17.4753654251926, -8.015731863969105, -1.1671802705439023],
              [-17.53252952641845, -8.012830713751619, -1.1870750155470124],
              [-17.58966937673865, -8.009847394460097, -1.2070919565622096],
              [-17.646784837160194, -8.0067790986119, -1.2272279621089361],
              [-17.7038757686901, -8.003623018724417, -1.2474799007066353],
              [-17.760942032335368, -8.000376347315024, -1.2678446408747501],
              [-17.817983489102996, -7.997036276901093, -1.2883190511327243],
              [-17.875, -7.9936, -1.3089],
              [-17.93257272545049, -7.990050101982633, -1.3298230597909495],
              [-17.99012047415872, -7.986440374333574, -1.3509026879284485],
              [-18.047643319331222, -7.982768203678687, -1.372135244936889],
              [-18.105141334174558, -7.979030976643852, -1.3935170913406631],
              [-18.16261459189527, -7.975226079854934, -1.415044587664163],
              [-18.220063165699905, -7.971350899937811, -1.4367140944317809],
              [-18.277487128795023, -7.967402823518351, -1.4585219721679086],
              [-18.334886554387154, -7.963379237222428, -1.4804645813969382],
              [-18.392261515682865, -7.959277527675912, -1.502538282643262],
              [-18.449612085888692, -7.955095081504676, -1.5247394364312719],
              [-18.506938338211192, -7.950829285334592, -1.5470644032853595],
              [-18.564240345856902, -7.946477525791532, -1.5695095437299176],
              [-18.621518182032375, -7.942037189501367, -1.5920712182893377],
              [-18.678771919944168, -7.9375056630899685, -1.6147457874880127],
              [-18.736001632798825, -7.93288033318321, -1.6375296118503337],
              [-18.793207393802884, -7.928158586406961, -1.6604190519006927],
              [-18.850389276162915, -7.923337809387096, -1.6834104681634825],
              [-18.90754735308544, -7.9184153887494855, -1.7065002211630953],
              [-18.964681697777024, -7.913388711120002, -1.7296846714239222],
              [-19.021792383444218, -7.908255163124517, -1.7529601794703558],
              [-19.078879483293566, -7.903012131388903, -1.776323105826789],
              [-19.13594307053161, -7.897657002539029, -1.7997698110176124],
              [-19.192983218364905, -7.892187163200771, -1.8232966555672188],
              [-19.25, -7.8866, -1.8469000000000002],
              [-19.30757081225919, -7.880854132479753, -1.8708487894572945],
              [-19.365115313910508, -7.875023103407899, -1.8949313845209528],
              [-19.422633782737332, -7.869104642729465, -1.9191435355396251],
              [-19.48012649652304, -7.863096480389471, -1.9434809928619623],
              [-19.537593733051004, -7.856996346332944, -1.9679395068366148],
              [-19.595035770104595, -7.850801970504908, -1.9925148278122327],
              [-19.65245288546719, -7.844511082850388, -2.017202706137467],
              [-19.709845356922166, -7.838121413314406, -2.041998892160966],
              [-19.767213462252908, -7.8316306918419905, -2.0668991362313847],
              [-19.824557479242777, -7.825036648378161, -2.0918991886973695],
              [-19.88187768567515, -7.818337012867945, -2.116994799907572],
              [-19.939174359333414, -7.811529515256366, -2.142181720210643],
              [-19.996447778000928, -7.80461188548845, -2.167455699955233],
              [-20.05369821946108, -7.797581853509218, -2.192812489489992],
              [-20.110925961497237, -7.790437149263697, -2.2182478391635714],
              [-20.16813128189278, -7.78317550269691, -2.24375749932462],
              [-20.225314458431082, -7.775794643753883, -2.2693372203217903],
              [-20.282475768895523, -7.76829230237964, -2.294982752503731],
              [-20.339615491069473, -7.760666208519206, -2.3206898462190946],
              [-20.396733902736308, -7.752914092117601, -2.34645425181653],
              [-20.453831281679403, -7.745033683119856, -2.372271719644687],
              [-20.51090790568213, -7.73702271147099, -2.3981380000522177],
              [-20.567964052527874, -7.72887890711603, -2.424048843387772],
              [-20.625, -7.7206, -2.45],
              [-20.682549537574737, -7.712119230998699, -2.476267341639777],
              [-20.740073595797387, -7.70352741607098, -2.5026379128960805],
              [-20.79757259136724, -7.694823066645559, -2.5291071645725096],
              [-20.85504694098361, -7.686004694151156, -2.5556705474726638],
              [-20.91249706134578, -7.677070810016484, -2.5823235124001407],
              [-20.969923369153058, -7.66801992567026, -2.60906151015854],
              [-21.02732628110475, -7.658850552541203, -2.6358799915514592],
              [-21.084706213900155, -7.6495612020580275, -2.662774407382499],
              [-21.142063584238564, -7.640150385649452, -2.6897402084552566],
              [-21.199398808819275, -7.630616614744191, -2.716772845573332],
              [-21.25671230434161, -7.620958400770963, -2.743867769540323],
              [-21.314004487504846, -7.611174255158485, -2.7710204311598288],
              [-21.371275775008293, -7.601262689335469, -2.798226281235448],
              [-21.42852658355126, -7.591222214730637, -2.8254807705707794],
              [-21.485757329833028, -7.581051342772702, -2.8527793499694214],
              [-21.54296843055291, -7.570748584890387, -2.8801174702349743],
              [-21.600160302410202, -7.560312452512401, -2.9074905821710346],
              [-21.657333362104215, -7.549741457067466, -2.934894136581203],
              [-21.714488026334223, -7.539034109984293, -2.962323584269077],
              [-21.771624711799557, -7.528188922691603, -2.989774376038257],
              [-21.828743835199493, -7.517204406618113, -3.0172419626923404],
              [-21.885845813233356, -7.506079073192539, -3.044721795034927],
              [-21.94293106260042, -7.494811433843595, -3.072209323869613],
              [-22.0, -7.4834000000000005, -3.0997000000000003],
              [-22.057514387449764, -7.471757067997424, -3.1274509273191535],
              [-22.1150055205141, -7.459982801073041, -3.155270752617369],
              [-22.17247392928767, -7.4480765958703685, -3.1831547139885785],
              [-22.229920143865122, -7.436037849032924, -3.211098049526714],
              [-22.287344694341108, -7.423865957204225, -3.239095997325709],
              [-22.344748110810304, -7.411560317027794, -3.2671437954794977],
              [-22.402130923367345, -7.399120325147142, -3.2952366820820087],
              [-22.4594936621069, -7.386545378205792, -3.3233698952271755],
              [-22.51683685712361, -7.373834872847262, -3.351538673008932],
              [-22.574161038512145, -7.360988205715071, -3.37973825352121],
              [-22.63146673636716, -7.3480047734527325, -3.4079638748579413],
              [-22.688754480783302, -7.33488397270377, -3.436210775113059],
              [-22.746024801855235, -7.321625200111699, -3.4644741923804956],
              [-22.803278229677602, -7.308227852320039, -3.4927493647541823],
              [-22.860515294345078, -7.294691325972306, -3.5210315303280537],
              [-22.917736525952304, -7.28101501771202, -3.549315927196041],
              [-22.97494245459394, -7.2671983241827, -3.5775977934520755],
              [-23.03213361036465, -7.253240642027864, -3.605872367190092],
              [-23.089310523359075, -7.239141367891026, -3.634134886504021],
              [-23.14647372367188, -7.224899898415709, -3.662380589487795],
              [-23.20362374139772, -7.21051563024543, -3.6906047142353486],
              [-23.260761106631243, -7.195987960023706, -3.718802498840612],
              [-23.317886349467123, -7.181316284394058, -3.746969181397518],
              [-23.375, -7.166499999999999, -3.7751],
              [-23.432467565639357, -7.151441630517928, -3.803410021543767],
              [-23.489915300329628, -7.136237215432451, -3.8317504250225083],
              [-23.54734382253259, -7.120887302892835, -3.8601165039485266],
              [-23.604753750709985, -7.10539244104834, -3.888503551834122],
              [-23.66214570332359, -7.089753178048232, -3.9169068621915946],
              [-23.71952029883514, -7.073970062041775, -3.9453217285332434],
              [-23.77687815570642, -7.058043641178229, -3.9737434443713715],
              [-23.83421989239918, -7.04197446360686, -4.002167303218278],
              [-23.89154612737517, -7.025763077476933, -4.030588598586265],
              [-23.948857479096166, -7.00941003093771, -4.059002623987632],
              [-24.006154566023916, -6.992915872138452, -4.087404672934679],
              [-24.06343800662018, -6.976281149228426, -4.115790038939708],
              [-24.12070841934672, -6.959506410356894, -4.144154015515018],
              [-24.177966422665293, -6.942592203673117, -4.17249189617291],
              [-24.235212635037662, -6.925539077326365, -4.200798974425687],
              [-24.292447674925583, -6.908347579465895, -4.229070543785646],
              [-24.34967216079082, -6.891018258240975, -4.25730189776509],
              [-24.406886711095126, -6.873551661800864, -4.285488329876317],
              [-24.46409194430027, -6.855948338294831, -4.313625133631632],
              [-24.521288478867994, -6.838208835872134, -4.341707602543331],
              [-24.57847693326007, -6.8203337026820385, -4.3697310301237176],
              [-24.63565792593826, -6.802323486873809, -4.397690709885091],
              [-24.69283207536432, -6.78417873659671, -4.425581935339752],
              [-24.75, -6.7659, -4.4534],
              [-24.80741160304579, -6.747396841287694, -4.481299719400317],
              [-24.8648079604311, -6.728742880567125, -4.50918890372572],
              [-24.922189728939124, -6.70993979627869, -4.537063261679309],
              [-24.979557565353065, -6.6909892668627995, -4.564918501964179],
              [-25.036912126456123, -6.671892970759854, -4.59275033328343],
              [-25.09425406903149, -6.652652586410256, -4.620554464340154],
              [-25.151584049862365, -6.633269792254411, -4.648326603837452],
              [-25.208902725731953, -6.61374626673272, -4.676062460478418],
              [-25.26621075342345, -6.594083688285589, -4.703757742966152],
              [-25.32350878972005, -6.574283735353419, -4.731408160003749],
              [-25.38079749140497, -6.554348086376615, -4.759009420294305],
              [-25.438077515261377, -6.53427841979558, -4.786557232540919],
              [-25.495349518072494, -6.5140764140507175, -4.814047305446687],
              [-25.552614156621516, -6.493743747582431, -4.841475347714705],
              [-25.609872087691635, -6.473282098831125, -4.868837068048071],
              [-25.667123968066043, -6.452693146237198, -4.896128175149881],
              [-25.724370454527968, -6.431978568241061, -4.923344377723234],
              [-25.781612203860583, -6.4111400432831145, -4.950481384471225],
              [-25.83884987284708, -6.390179249803758, -4.97753490409695],
              [-25.896084118270686, -6.3690978662434015, -5.004500645303509],
              [-25.953315596914578, -6.347897571042441, -5.031374316793994],
              [-26.010544965561966, -6.326580042641287, -5.058151627271509],
              [-26.067772880996042, -6.305146959480339, -5.084828285439145],
              [-26.125, -6.2836, -5.1114],
              [-26.182351381938073, -6.261874194640107, -5.137954337414634],
              [-26.23969260437817, -6.240003222002648, -5.164459040917093],
              [-26.297024344620162, -6.217989792313536, -5.190910451842267],
              [-26.354347279963918, -6.195836615798684, -5.217304911525039],
              [-26.41166208770929, -6.173546402684002, -5.243638761300297],
              [-26.468969445156162, -6.151121863195402, -5.269908342502923],
              [-26.526270029604376, -6.128565707558795, -5.296109996467806],
              [-26.583564518353818, -6.105880646000093, -5.322240064529829],
              [-26.64085358870433, -6.083069388745209, -5.348294888023879],
              [-26.698137917955805, -6.060134646020056, -5.374270808284841],
              [-26.755418183408075, -6.037079128050541, -5.400164166647601],
              [-26.81269506236103, -6.0139055450625785, -5.425971304447043],
              [-26.869969232114528, -5.990616607282082, -5.451688563018054],
              [-26.927241369968428, -5.967215024934959, -5.477312283695521],
              [-26.984512153222596, -5.9437035082471255, -5.502838807814326],
              [-27.041782259176905, -5.920084767444491, -5.528264476709359],
              [-27.099052365131207, -5.896361512752968, -5.553585631715501],
              [-27.156323148385383, -5.872536454398467, -5.57879861416764],
              [-27.213595286239286, -5.848612302606901, -5.603899765400662],
              [-27.270869455992784, -5.824591767604181, -5.628885426749453],
              [-27.32814633494573, -5.800477559616219, -5.653751939548894],
              [-27.385426600398013, -5.776272388868928, -5.678495645133876],
              [-27.442710929649476, -5.751978965588217, -5.703112884839283],
              [-27.499999999999996, -5.727599999999999, -5.727599999999999],
              [-27.557289070350514, -5.703112884839283, -5.751978965588216],
              [-27.614573399601984, -5.678495645133877, -5.776272388868928],
              [-27.671853665054265, -5.653751939548896, -5.80047755961622],
              [-27.72913054400722, -5.628885426749452, -5.824591767604182],
              [-27.786404713760714, -5.603899765400663, -5.8486123026069015],
              [-27.84367685161461, -5.578798614167642, -5.872536454398467],
              [-27.900947634868782, -5.553585631715501, -5.896361512752969],
              [-27.958217740823088, -5.528264476709358, -5.920084767444491],
              [-28.015487846777397, -5.502838807814326, -5.9437035082471255],
              [-28.072758630031565, -5.477312283695521, -5.9672150249349585],
              [-28.130030767885472, -5.451688563018055, -5.990616607282082],
              [-28.187304937638967, -5.425971304447043, -6.013905545062579],
              [-28.244581816591918, -5.400164166647601, -6.037079128050541],
              [-28.301862082044195, -5.374270808284841, -6.060134646020056],
              [-28.35914641129566, -5.348294888023879, -6.08306938874521],
              [-28.41643548164618, -5.322240064529829, -6.105880646000093],
              [-28.473729970395617, -5.296109996467806, -6.1285657075587965],
              [-28.531030554843838, -5.269908342502924, -6.151121863195403],
              [-28.5883379122907, -5.243638761300297, -6.1735464026840035],
              [-28.645652720036075, -5.217304911525041, -6.195836615798685],
              [-28.70297565537983, -5.190910451842268, -6.217989792313537],
              [-28.76030739562183, -5.164459040917093, -6.240003222002649],
              [-28.817648618061924, -5.137954337414632, -6.261874194640105],
              [-28.875, -5.1114, -6.2836],
              [-28.932227119003958, -5.084828285439144, -6.3051469594803375],
              [-28.989455034438038, -5.058151627271509, -6.326580042641286],
              [-29.046684403085415, -5.031374316793995, -6.347897571042441],
              [-29.103915881729307, -5.004500645303508, -6.369097866243399],
              [-29.16115012715292, -4.9775349040969505, -6.390179249803758],
              [-29.21838779613942, -4.9504813844712245, -6.4111400432831145],
              [-29.27562954547203, -4.923344377723233, -6.431978568241061],
              [-29.33287603193395, -4.896128175149881, -6.4526931462372],
              [-29.39012791230837, -4.868837068048071, -6.473282098831125],
              [-29.447385843378484, -4.841475347714705, -6.493743747582432],
              [-29.504650481927502, -4.814047305446686, -6.5140764140507175],
              [-29.561922484738623, -4.786557232540918, -6.53427841979558],
              [-29.61920250859503, -4.759009420294305, -6.554348086376615],
              [-29.67649121027995, -4.731408160003749, -6.5742837353534185],
              [-29.73378924657655, -4.703757742966153, -6.59408368828559],
              [-29.791097274268044, -4.676062460478418, -6.61374626673272],
              [-29.848415950137635, -4.648326603837452, -6.633269792254411],
              [-29.905745930968514, -4.620554464340155, -6.652652586410257],
              [-29.96308787354388, -4.592750333283429, -6.671892970759854],
              [-30.020442434646935, -4.564918501964179, -6.6909892668628],
              [-30.077810271060873, -4.537063261679309, -6.709939796278691],
              [-30.135192039568903, -4.509188903725719, -6.7287428805671246],
              [-30.19258839695421, -4.481299719400316, -6.747396841287694],
              [-30.25, -4.4534, -6.7659],
              [-30.30716792463568, -4.425581935339752, -6.784178736596709],
              [-30.36434207406173, -4.39769070988509, -6.802323486873808],
              [-30.42152306673993, -4.369731030123716, -6.820333702682038],
              [-30.47871152113201, -4.341707602543331, -6.838208835872134],
              [-30.53590805569974, -4.313625133631632, -6.85594833829483],
              [-30.59311328890487, -4.285488329876317, -6.873551661800864],
              [-30.650327839209176, -4.25730189776509, -6.891018258240975],
              [-30.70755232507441, -4.229070543785645, -6.908347579465897],
              [-30.764787364962338, -4.200798974425687, -6.925539077326365],
              [-30.822033577334704, -4.172491896172911, -6.942592203673119],
              [-30.879291580653277, -4.144154015515018, -6.959506410356893],
              [-30.936561993379822, -4.115790038939707, -6.976281149228427],
              [-30.993845433976084, -4.087404672934679, -6.992915872138452],
              [-31.051142520903838, -4.059002623987633, -7.00941003093771],
              [-31.108453872624825, -4.030588598586265, -7.025763077476934],
              [-31.165780107600824, -4.002167303218279, -7.041974463606861],
              [-31.223121844293587, -3.9737434443713715, -7.05804364117823],
              [-31.280479701164857, -3.9453217285332434, -7.0739700620417745],
              [-31.337854296676422, -3.9169068621915946, -7.089753178048233],
              [-31.395246249290015, -3.8885035518341224, -7.105392441048342],
              [-31.452656177467418, -3.860116503948527, -7.120887302892834],
              [-31.510084699670376, -3.831750425022509, -7.136237215432453],
              [-31.56753243436065, -3.8034100215437676, -7.151441630517928],
              [-31.625, -3.7751, -7.166500000000001],
              [-31.682113650532877, -3.746969181397518, -7.1813162843940574],
              [-31.739238893368746, -3.718802498840612, -7.195987960023707],
              [-31.79637625860228, -3.6906047142353486, -7.21051563024543],
              [-31.85352627632812, -3.662380589487796, -7.2248998984157105],
              [-31.910689476640922, -3.634134886504021, -7.239141367891026],
              [-31.967866389635347, -3.605872367190092, -7.253240642027863],
              [-32.02505754540606, -3.5775977934520764, -7.267198324182701],
              [-32.08226347404769, -3.54931592719604, -7.281015017712019],
              [-32.13948470565492, -3.5210315303280537, -7.294691325972307],
              [-32.1967217703224, -3.492749364754183, -7.308227852320039],
              [-32.253975198144765, -3.464474192380495, -7.321625200111699],
              [-32.3112455192167, -3.436210775113059, -7.33488397270377],
              [-32.36853326363284, -3.4079638748579413, -7.348004773452733],
              [-32.425838961487855, -3.37973825352121, -7.360988205715071],
              [-32.483163142876386, -3.3515386730089323, -7.3738348728472625],
              [-32.5405063378931, -3.3233698952271755, -7.386545378205792],
              [-32.597869076632655, -3.2952366820820087, -7.399120325147143],
              [-32.6552518891897, -3.267143795479497, -7.411560317027792],
              [-32.71265530565889, -3.23909599732571, -7.423865957204226],
              [-32.770079856134885, -3.2110980495267145, -7.436037849032923],
              [-32.82752607071233, -3.183154713988578, -7.4480765958703685],
              [-32.88499447948589, -3.155270752617369, -7.45998280107304],
              [-32.94248561255024, -3.127450927319154, -7.471757067997426],
              [-33.0, -3.0997, -7.4834],
              [-33.057068937399585, -3.0722093238696138, -7.494811433843595],
              [-33.11415418676665, -3.044721795034926, -7.506079073192538],
              [-33.1712561648005, -3.0172419626923404, -7.517204406618113],
              [-33.22837528820044, -2.989774376038257, -7.528188922691603],
              [-33.28551197366578, -2.962323584269077, -7.539034109984294],
              [-33.34266663789579, -2.934894136581203, -7.549741457067464],
              [-33.3998396975898, -2.9074905821710346, -7.560312452512401],
              [-33.457031569447096, -2.880117470234974, -7.570748584890387],
              [-33.51424267016697, -2.8527793499694214, -7.581051342772705],
              [-33.57147341644875, -2.825480770570779, -7.591222214730637],
              [-33.62872422499171, -2.798226281235448, -7.601262689335469],
              [-33.685995512495154, -2.7710204311598283, -7.611174255158483],
              [-33.743287695658395, -2.743867769540323, -7.620958400770963],
              [-33.80060119118072, -2.716772845573332, -7.6306166147441905],
              [-33.85793641576144, -2.689740208455257, -7.640150385649452],
              [-33.915293786099845, -2.662774407382499, -7.6495612020580275],
              [-33.97267371889525, -2.6358799915514592, -7.658850552541203],
              [-34.03007663084694, -2.60906151015854, -7.6680199256702615],
              [-34.087502938654225, -2.5823235124001407, -7.677070810016485],
              [-34.1449530590164, -2.5556705474726638, -7.686004694151157],
              [-34.202427408632765, -2.5291071645725096, -7.694823066645559],
              [-34.25992640420261, -2.5026379128960805, -7.70352741607098],
              [-34.31745046242526, -2.476267341639777, -7.712119230998698],
              [-34.375, -2.45, -7.7206],
              [-34.43203594747212, -2.424048843387772, -7.72887890711603],
              [-34.48909209431786, -2.3981380000522172, -7.73702271147099],
              [-34.54616871832061, -2.372271719644687, -7.745033683119857],
              [-34.60326609726369, -2.3464542518165294, -7.752914092117602],
              [-34.660384508930534, -2.320689846219095, -7.760666208519206],
              [-34.717524231104484, -2.294982752503732, -7.768292302379641],
              [-34.774685541568914, -2.2693372203217903, -7.775794643753883],
              [-34.831868718107216, -2.2437574993246203, -7.783175502696911],
              [-34.889074038502756, -2.218247839163571, -7.790437149263697],
              [-34.946301780538924, -2.1928124894899916, -7.797581853509217],
              [-35.00355222199907, -2.167455699955233, -7.804611885488449],
              [-35.06082564066659, -2.142181720210643, -7.811529515256366],
              [-35.11812231432484, -2.116994799907572, -7.818337012867945],
              [-35.17544252075723, -2.091899188697369, -7.825036648378161],
              [-35.232786537747096, -2.0668991362313838, -7.831630691841989],
              [-35.29015464307783, -2.0419988921609664, -7.838121413314406],
              [-35.34754711453281, -2.0172027061374664, -7.844511082850387],
              [-35.404964229895405, -1.9925148278122322, -7.850801970504906],
              [-35.462406266948996, -1.9679395068366143, -7.856996346332942],
              [-35.51987350347696, -1.943480992861962, -7.86309648038947],
              [-35.577366217262664, -1.9191435355396251, -7.869104642729464],
              [-35.63488468608949, -1.8949313845209532, -7.875023103407901],
              [-35.69242918774081, -1.8708487894572947, -7.880854132479752],
              [-35.75, -1.8468999999999998, -7.8866],
              [-35.8070167816351, -1.8232966555672188, -7.892187163200772],
              [-35.8640569294684, -1.7997698110176124, -7.89765700253903],
              [-35.92112051670644, -1.7763231058267888, -7.903012131388902],
              [-35.97820761655578, -1.7529601794703558, -7.908255163124517],
              [-36.03531830222297, -1.7296846714239225, -7.913388711120001],
              [-36.09245264691456, -1.706500221163095, -7.9184153887494855],
              [-36.14961072383709, -1.683410468163483, -7.923337809387097],
              [-36.206792606197126, -1.6604190519006927, -7.928158586406962],
              [-36.26399836720118, -1.6375296118503337, -7.93288033318321],
              [-36.32122808005583, -1.6147457874880122, -7.9375056630899685],
              [-36.37848181796762, -1.592071218289338, -7.942037189501367],
              [-36.435759654143105, -1.5695095437299176, -7.946477525791532],
              [-36.493061661788815, -1.5470644032853595, -7.950829285334594],
              [-36.55038791411131, -1.5247394364312719, -7.955095081504677],
              [-36.60773848431714, -1.502538282643262, -7.959277527675912],
              [-36.66511344561285, -1.4804645813969386, -7.963379237222428],
              [-36.722512871204984, -1.458521972167909, -7.967402823518354],
              [-36.77993683430009, -1.4367140944317809, -7.9713508999378115],
              [-36.83738540810473, -1.415044587664163, -7.975226079854935],
              [-36.894858665825446, -1.3935170913406636, -7.979030976643853],
              [-36.952356680668785, -1.3721352449368889, -7.982768203678687],
              [-37.00987952584129, -1.3509026879284485, -7.986440374333574],
              [-37.067427274549516, -1.3298230597909495, -7.990050101982634],
              [-37.125, -1.3089000000000002, -7.993600000000001],
              [-37.182016510897014, -1.2883190511327243, -7.997036276901093],
              [-37.23905796766463, -1.2678446408747504, -8.000376347315024],
              [-37.29612423130989, -1.2474799007066355, -8.003623018724419],
              [-37.353215162839795, -1.2272279621089361, -8.006779098611904],
              [-37.41033062326135, -1.2070919565622096, -8.009847394460097],
              [-37.46747047358154, -1.1870750155470124, -8.012830713751619],
              [-37.52463457480739, -1.1671802705439023, -8.015731863969105],
              [-37.58182278794591, -1.1474108530334357, -8.018553652595168],
              [-37.63903497400409, -1.1277698944961698, -8.021298887112437],
              [-37.69627099398894, -1.1082605264126615, -8.023970375003534],
              [-37.75353070890746, -1.088885880263468, -8.026570923751082],
              [-37.81081397976666, -1.0696490875291458, -8.029103340837706],
              [-37.86812066757355, -1.0505532796902521, -8.031570433746026],
              [-37.925450633335124, -1.0316015882273437, -8.03397500995867],
              [-37.982803738058394, -1.0127971446209783, -8.03631987695826],
              [-38.04017984275037, -0.9941430803517121, -8.03860784222742],
              [-38.09757880841805, -0.9756425269001022, -8.04084171324877],
              [-38.15500049606844, -0.9572986157467057, -8.043024297504937],
              [-38.21244476670854, -0.9391144783720797, -8.045158402478544],
              [-38.26991148134536, -0.9210932462567812, -8.047246835652214],
              [-38.327400500985924, -0.903238050881367, -8.04929240450857],
              [-38.38491168663722, -0.8855520237263941, -8.051297916530238],
              [-38.442444899306224, -0.8680382962724195, -8.05326617919984],
              [-38.5, -0.8507, -8.0552],
              [-38.55703523093357, -0.8336795847044458, -8.057063000194061],
              [-38.614095677204084, -0.8167932648532598, -8.058854858510392],
              [-38.67118094109639, -0.8000434019209708, -8.060578155558469],
              [-38.72829062489537, -0.783432357382109, -8.062235471947785],
              [-38.785424330885924, -0.7669624927112035, -8.063829388287818],
              [-38.84258166135293, -0.7506361693827841, -8.065362485188055],
              [-38.89976221858127, -0.7344557488713802, -8.066837343257983],
              [-38.95696560485583, -0.7184235926515213, -8.068256543107085],
              [-39.01419142246151, -0.702542062197737, -8.069622665344848],
              [-39.07143927368316, -0.686813518984557, -8.07093829058075],
              [-39.12870876080568, -0.6712403244865104, -8.072205999424284],
              [-39.18599948611397, -0.655824840178127, -8.07342837248493],
              [-39.243311051892896, -0.6405694275339364, -8.074607990372177],
              [-39.30064306042733, -0.6254764480284678, -8.075747433695502],
              [-39.357995114002186, -0.6105482631362509, -8.0768492830644],
              [-39.41536681490233, -0.5957872343318154, -8.077916119088345],
              [-39.47275776541264, -0.5811957230896906, -8.07895052237683],
              [-39.530167567818026, -0.5667760908844063, -8.07995507353934],
              [-39.58759582440335, -0.5525306991904918, -8.080932353185354],
              [-39.645042137453494, -0.5384619094824766, -8.081884941924363],
              [-39.702506109253335, -0.5245720832348901, -8.082815420365844],
              [-39.75998734208779, -0.5108635819222624, -8.083726369119288],
              [-39.817485438241704, -0.49733876701912244, -8.084620368794177],
              [-39.875, -0.484, -8.0855],
              [-39.93207617861746, -0.4709371166707797, -8.086342508105172],
              [-39.98917562710821, -0.4580285096957092, -8.087138705352547],
              [-40.04629772750201, -0.44527597202249386, -8.08789064786971],
              [-40.10344186182855, -0.43268129659883925, -8.088600391784237],
              [-40.16060741211754, -0.42024627637245093, -8.089269993223716],
              [-40.21779376039871, -0.4079727042910344, -8.08990150831573],
              [-40.275000288701776, -0.39586237330229507, -8.090496993187859],
              [-40.332226379056465, -0.3839170763539387, -8.091058503967691],
              [-40.38947141349247, -0.37213860639367047, -8.091588096782804],
              [-40.44673477403954, -0.3605287563691962, -8.092087827760786],
              [-40.504015842727355, -0.34908931922822123, -8.092559753029214],
              [-40.561314001585664, -0.3378220879184512, -8.093005928715678],
              [-40.618628632644175, -0.32672885538759144, -8.093428410947755],
              [-40.67595911793259, -0.3158114145833478, -8.093829255853034],
              [-40.73330483948065, -0.30507155845342543, -8.094210519559091],
              [-40.790665179318054, -0.29451107994553005, -8.094574258193514],
              [-40.84803951947453, -0.2841317720073673, -8.094922527883886],
              [-40.90542724197979, -0.2739354275866424, -8.095257384757787],
              [-40.962827728863545, -0.263923839631061, -8.095580884942802],
              [-41.02024036215553, -0.2540988010883287, -8.095895084566514],
              [-41.077664523885446, -0.24446210490615086, -8.096202039756506],
              [-41.13509959608303, -0.23501554403223318, -8.096503806640365],
              [-41.19254496077797, -0.22576091141428095, -8.096802441345668],
              [-41.25, -0.2167, -8.0971],
              [-41.30713563907009, -0.20787423918484327, -8.09738308652646],
              [-41.36429079422028, -0.1992203271118925, -8.0976413076888],
              [-41.42146465429654, -0.19073929540501858, -8.097876031453353],
              [-41.478656408144815, -0.18243217568809258, -8.098088625786456],
              [-41.535865244611045, -0.17429999958498557, -8.098280458654441],
              [-41.5930903525412, -0.16634379871956853, -8.098452898023647],
              [-41.650330920781236, -0.1585646047157125, -8.098607311860409],
              [-41.70758613817709, -0.15096344919728844, -8.098745068131063],
              [-41.76485519357472, -0.14354136378816737, -8.098867534801936],
              [-41.82213727582007, -0.13629938011222034, -8.098976079839371],
              [-41.87943157375911, -0.12923852979331832, -8.099072071209703],
              [-41.936737276237785, -0.1223598444553323, -8.099156876879265],
              [-41.99405357210205, -0.1156643557221334, -8.099231864814392],
              [-42.051379650197845, -0.1091530952175925, -8.09929840298142],
              [-42.108714699371134, -0.1028270945655807, -8.099357859346686],
              [-42.16605790846786, -0.09668738538996902, -8.099411601876522],
              [-42.223408466333986, -0.09073499931462838, -8.099460998537264],
              [-42.28076556181547, -0.08497096796342994, -8.09950741729525],
              [-42.338128383758246, -0.07939632296024454, -8.099552226116808],
              [-42.39549612100828, -0.07401209592894328, -8.099596792968281],
              [-42.45286796241152, -0.06881931849339723, -8.099642485816002],
              [-42.510243096813916, -0.0638190222774773, -8.099690672626307],
              [-42.56762071306143, -0.059012238905054575, -8.099742721365526],
              [-42.625, -0.054400000000000004, -8.099800000000002],
              [-42.681403882407466, -0.05005220073602547, -8.099856043102514],
              [-42.73634727716529, -0.04599996240900099, -8.099904184330297],
              [-42.790039868766286, -0.04222765871642508, -8.099944935483233],
              [-42.84269134170331, -0.03871966335579642, -8.099978808361202],
              [-42.894511380469226, -0.035460350024613584, -8.100006314764094],
              [-42.94570966955688, -0.03243409242037519, -8.10002796649179],
              [-42.99649589345913, -0.02962526424057988, -8.100044275344176],
              [-43.04707973666878, -0.0270182391827262, -8.100055753121136],
              [-43.097670883678745, -0.024597390944312826, -8.100062911622551],
              [-43.14847901898183, -0.02234709322283832, -8.100066262648308],
              [-43.1997138270709, -0.020251719715801315, -8.100066317998296],
              [-43.251584992438815, -0.01829564412070043, -8.100063589472391],
              [-43.304302199578395, -0.016463240135034248, -8.100058588870478],
              [-43.35807513298252, -0.014738881456301391, -8.100051827992448],
              [-43.41311347714403, -0.013106941782000465, -8.100043818638179],
              [-43.46962691655576, -0.011551794809630093, -8.10003507260756],
              [-43.52782513571059, -0.010057814236688889, -8.10002610170047],
              [-43.58791781910135, -0.00860937376067544, -8.100017417716796],
              [-43.650114651220875, -0.007190847079088362, -8.10000953245642],
              [-43.714625316562035, -0.005786607889426274, -8.100002957719232],
              [-43.78165949961769, -0.004381029889187796, -8.099998205305111],
              [-43.85142688488066, -0.00295848677587151, -8.099995787013942],
              [-43.92413715684381, -0.0015033522469760422, -8.09999621464561],
              [-44.0, 0.0, -8.1],
              [-44.16777278723189, 0.002939248247585182, -8.100010806059732],
              [-44.34700395239144, 0.005378435356639804, -8.100019773659398],
              [-44.53710601563596, 0.007350898736399233, -8.100027025363001],
              [-44.737491497122775, 0.00888997579609885, -8.100032683734545],
              [-44.94757291700918, 0.010029003944974014, -8.100036871338032],
              [-45.166762795452506, 0.010801320592260103, -8.100039710737473],
              [-45.39447365261005, 0.011240263147192482, -8.100041324496864],
              [-45.63011800863913, 0.01137916901900653, -8.100041835180217],
              [-45.87310838369706, 0.011251375616937608, -8.100041365351535],
              [-46.12285729794114, 0.01089022035022109, -8.100040037574818],
              [-46.378777271528705, 0.010329040628092355, -8.100037974414075],
              [-46.64028082461705, 0.009601173859786762, -8.100035298433312],
              [-46.9067804773635, 0.008739957454539683, -8.100032132196525],
              [-47.17768874992534, 0.007778728821586495, -8.100028598267727],
              [-47.45241816245991, 0.006750825370162567, -8.100024819210923],
              [-47.73038123512451, 0.005689584509503269, -8.10002091759011],
              [-48.01099048807647, 0.0046283436488439664, -8.1000170159693],
              [-48.293658441473085, 0.003600440197420037, -8.100013236912492],
              [-48.57779761547164, 0.002639211564466847, -8.100009702983693],
              [-48.86282053022949, 0.0017779951592197711, -8.100006536746909],
              [-49.14813970590395, 0.0010501283909141773, -8.100003860766144],
              [-49.433167662652316, 0.0004889486687854371, -8.1000017976054],
              [-49.717316920631895, 0.00012779340206892106, -8.100000469828684],
              [-50.0, 0.0, -8.100000000000001],
              [-50.368061480138685, 0.0, -8.099999999999998],
              [-50.744392273675345, 0.0, -8.100000000000001],
              [-51.12844109305007, 0.0, -8.1],
              [-51.51965665070303, 0.0, -8.1],
              [-51.917487659074354, 0.0, -8.1],
              [-52.32138283060418, 0.0, -8.099999999999998],
              [-52.73079087773265, 0.0, -8.1],
              [-53.14516051289987, 0.0, -8.1],
              [-53.56394044854603, 0.0, -8.100000000000001],
              [-53.98657939711122, 0.0, -8.100000000000001],
              [-54.41252607103558, 0.0, -8.099999999999998],
              [-54.841229182759264, 0.0, -8.099999999999998],
              [-55.27213744472242, 0.0, -8.099999999999998],
              [-55.70469956936516, 0.0, -8.100000000000001],
              [-56.138364269127614, 0.0, -8.1],
              [-56.57258025644994, 0.0, -8.099999999999998],
              [-57.00679624377226, 0.0, -8.1],
              [-57.44046094353473, 0.0, -8.1],
              [-57.87302306817747, 0.0, -8.1],
              [-58.3039313301406, 0.0, -8.1],
              [-58.73263444186429, 0.0, -8.099999999999998],
              [-59.15858111578868, 0.0, -8.100000000000001],
              [-59.58122006435387, 0.0, -8.1],
              [-60.0, 0.0, -8.1],
              [-60.415908837132804, 0.0, -8.1],
              [-60.830433811638514, 0.0, -8.1],
              [-61.243772618178184, 0.0, -8.1],
              [-61.65612295141281, 0.0, -8.100000000000001],
              [-62.0676825060034, 0.0, -8.100000000000001],
              [-62.47864897661094, 0.0, -8.1],
              [-62.889220057896466, 0.0, -8.1],
              [-63.29959344452097, 0.0, -8.1],
              [-63.7099668311455, 0.0, -8.100000000000001],
              [-64.12053791243103, 0.0, -8.100000000000001],
              [-64.53150438303858, 0.0, -8.1],
              [-64.94306393762915, 0.0, -8.1],
              [-65.35541427086378, 0.0, -8.100000000000001],
              [-65.76875307740345, 0.0, -8.100000000000001],
              [-66.18327805190916, 0.0, -8.1],
              [-66.59918688904196, 0.0, -8.1],
              [-67.01667728346284, 0.0, -8.100000000000001],
              [-67.4359469298328, 0.0, -8.099999999999998],
              [-67.85719352281286, 0.0, -8.1],
              [-68.28061475706403, 0.0, -8.1],
              [-68.70640832724732, 0.0, -8.100000000000001],
              [-69.13477192802375, 0.0, -8.1],
              [-69.5659032540543, 0.0, -8.1],
              [-70.0, 0.0, -8.100000000000001],
              [-70.47908390486513, 0.0, -8.1],
              [-70.96172631362847, 0.0, -8.1],
              [-71.44768999269678, 0.0, -8.099999999999998],
              [-71.93673770847683, 0.0, -8.1],
              [-72.42863222737543, 0.0, -8.1],
              [-72.92313631579935, 0.0, -8.100000000000001],
              [-73.4200127401554, 0.0, -8.1],
              [-73.91902426685034, 0.0, -8.1],
              [-74.41993366229099, 0.0, -8.1],
              [-74.92250369288412, 0.0, -8.099999999999998],
              [-75.42649712503652, 0.0, -8.1],
              [-75.93167672515499, 0.0, -8.1],
              [-76.4378052596463, 0.0, -8.1],
              [-76.94464549491722, 0.0, -8.1],
              [-77.45196019737459, 0.0, -8.1],
              [-77.95951213342518, 0.0, -8.1],
              [-78.46706406947577, 0.0, -8.100000000000001],
              [-78.97437877193312, 0.0, -8.099999999999998],
              [-79.48121900720406, 0.0, -8.100000000000001],
              [-79.98734754169537, 0.0, -8.100000000000001],
              [-80.49252714181384, 0.0, -8.099999999999998],
              [-80.99652057396624, 0.0, -8.1],
              [-81.49909060455934, 0.0, -8.1],
              [-82.0, 0.0, -8.1]
            ],
            "space": "component",
            "fit": [
              [35.0, -3.4545, 0.0],
              [32.0, -4.4292, 0.0],
              [28.0, -5.7289, 0.0],
              [26.375, -6.2152, 0.0],
              [24.75, -6.6238, 0.0],
              [23.125, -6.9633, 0.0],
              [21.5, -7.2423, 0.0],
              [19.875, -7.4695, 0.0],
              [18.25, -7.6536, 0.0],
              [16.625, -7.8031, 0.0],
              [15.0, -7.9266, 0.0],
              [13.375, -8.0279, 0.0],
              [11.75, -8.1071, 0.0],
              [10.125, -8.1665, 0.0],
              [8.5, -8.208, 0.0],
              [6.875, -8.234, 0.0],
              [5.25, -8.2464, 0.0],
              [3.625, -8.2475, 0.0],
              [2.0, -8.2394, 0.0],
              [0.375, -8.2242, 0.0],
              [-1.25, -8.2041, 0.0],
              [-2.875, -8.1812, 0.0],
              [-4.5, -8.1577, 0.0],
              [-6.125, -8.1357, 0.0],
              [-7.75, -8.1173, 0.0],
              [-9.375, -8.1047, 0.0],
              [-11.0, -8.1, 0.0],
              [-12.375, -8.0998, -0.0544],
              [-13.75, -8.0971, -0.2167],
              [-15.125, -8.0855, -0.484],
              [-16.5, -8.0552, -0.8507],
              [-17.875, -7.9936, -1.3089],
              [-19.25, -7.8866, -1.8469],
              [-20.625, -7.7206, -2.45],
              [-22.0, -7.4834, -3.0997],
              [-23.375, -7.1665, -3.7751],
              [-24.75, -6.7659, -4.4534],
              [-26.125, -6.2836, -5.1114],
              [-27.5, -5.7276, -5.7276],
              [-28.875, -5.1114, -6.2836],
              [-30.25, -4.4534, -6.7659],
              [-31.625, -3.7751, -7.1665],
              [-33.0, -3.0997, -7.4834],
              [-34.375, -2.45, -7.7206],
              [-35.75, -1.8469, -7.8866],
              [-37.125, -1.3089, -7.9936],
              [-38.5, -0.8507, -8.0552],
              [-39.875, -0.484, -8.0855],
              [-41.25, -0.2167, -8.0971],
              [-42.625, -0.0544, -8.0998],
              [-44.0, 0.0, -8.1],
              [-50.0, 0.0, -8.1],
              [-60.0, 0.0, -8.1],
              [-70.0, 0.0, -8.1],
              [-82.0, 0.0, -8.1]
            ]
          }
        ],
        "wires_joined": true,
        "counters": {
          "k": 10,
          "w": 9
        },
        "view": {
          "three_d": true,
          "no_plane_chosen": true
        }
      }
    },
    {
      "id": 104,
      "name": "Pipe2",
      "suppressed": false,
      "body_names": [
        "RearCasingTop"
      ],
      "requested_body_names": [
        "RearCasingTop"
      ],
      "param_names": [
        "d30"
      ],
      "type": "pipe",
      "path_sketch": 102,
      "path": [
        "w9"
      ],
      "diameter": "channel_dia + 3.1",
      "operation": "new_body"
    },
    {
      "id": 105,
      "name": "Pipe3",
      "suppressed": false,
      "body_names": [
        "RearCasingBot"
      ],
      "requested_body_names": [
        "RearCasingBot"
      ],
      "param_names": [
        "d31"
      ],
      "type": "pipe",
      "path_sketch": 103,
      "path": [
        "w9"
      ],
      "diameter": "channel_dia + 3.1",
      "operation": "new_body"
    },
    {
      "id": 106,
      "name": "Cylinder2",
      "suppressed": false,
      "param_names": [
        "d32",
        "d33"
      ],
      "participants": [
        "RearCasingTop",
        "RearCasingBot"
      ],
      "type": "cylinder",
      "base": [-88.0, 0.0, 0.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "sleeve_r - 0.02",
      "height": "88",
      "operation": "intersect"
    },
    {
      "id": 107,
      "name": "Combine2",
      "suppressed": false,
      "name_kept_by": [],
      "type": "combine",
      "target": "StealthBarEndCore",
      "tools": [
        "RearCasingTop",
        "RearCasingBot"
      ],
      "operation": "join",
      "keep_tools": false
    },
    {
      "id": 108,
      "name": "RearKnotOuter",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [-91.6, 0.0, 0.0],
          "x_dir": [0.0, 1.0, 0.0],
          "y_dir": [0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [0.0, 6.749999999999999],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-4.8, 6.75],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [4.8, 6.75],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [4.8, 11.5],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [-4.8, 11.5],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-0.0, -6.749999999999999],
            "fixed": false
          },
          {
            "id": "a2.start",
            "pos": [4.8, -6.75],
            "fixed": false
          },
          {
            "id": "a2.end",
            "pos": [-4.8, -6.75],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [4.8, -11.5],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [-4.8, -11.5],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l1",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 5,
            "b": 2,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 6,
            "a": 7,
            "b": 8,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 7,
            "b": 9,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 9,
            "b": 10,
            "construction": false
          },
          {
            "id": "l6",
            "type": "line",
            "a": 10,
            "b": 8,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "a": 2,
          "l": 6
        }
      }
    },
    {
      "id": 109,
      "name": "Extrude7",
      "suppressed": false,
      "body_names": [
        "RearKnotCasing",
        "RearKnotCasing (2)"
      ],
      "requested_body_names": [
        "RearKnotCasing"
      ],
      "param_names": [
        "d34"
      ],
      "type": "extrude",
      "sketch": 108,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "13.80",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "new_body"
    },
    {
      "id": 110,
      "name": "Cylinder3",
      "suppressed": false,
      "param_names": [
        "d35",
        "d36"
      ],
      "participants": [
        "RearKnotCasing",
        "RearKnotCasing (2)"
      ],
      "type": "cylinder",
      "base": [-92.0, 0.0, 0.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "sleeve_r - 0.02",
      "height": "14.5",
      "operation": "intersect"
    },
    {
      "id": 314,
      "name": "RearKnotCasingRampTop",
      "suppressed": false,
      "param_names": [
        "d17"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-91.6, -4.800000000000001, 1.9499999999999993],
          "max": [-77.8, 4.800000000000001, 9.930000000000001]
        }
      ],
      "edge_names": [
        "F109:side:a1|F109:top"
      ],
      "type": "chamfer",
      "edges": [
        [-77.8, 0.0, 1.95]
      ],
      "distance": "2.55",
      "body": "RearKnotCasing",
      "measure": "exact"
    },
    {
      "id": 315,
      "name": "RearKnotCasingRampBot",
      "suppressed": false,
      "param_names": [
        "d19"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-91.60000000000001, -4.800000000000001, -9.929999999999998],
          "max": [-77.79999999999998, 4.800000000000001, -1.9499999999999993]
        }
      ],
      "edge_names": [
        "F109:side:a2|F109:top"
      ],
      "type": "chamfer",
      "edges": [
        [-77.8, 0.0, -1.95]
      ],
      "distance": "2.55",
      "body": "RearKnotCasing (2)",
      "measure": "exact"
    },
    {
      "id": 111,
      "name": "Combine3",
      "suppressed": false,
      "name_kept_by": [],
      "type": "combine",
      "target": "StealthBarEndCore",
      "tools": [
        "RearKnotCasing",
        "RearKnotCasing (2)"
      ],
      "operation": "join",
      "keep_tools": false
    },
    {
      "id": 112,
      "name": "Cylinder4",
      "suppressed": false,
      "body_names": [
        "BoreCutter"
      ],
      "requested_body_names": [
        "BoreCutter"
      ],
      "param_names": [
        "d37",
        "d38"
      ],
      "type": "cylinder",
      "base": [-50.5, 0.0, 0.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "bore_bolt_r",
      "height": "40.30",
      "operation": "new_body"
    },
    {
      "id": 113,
      "name": "Pipe4",
      "suppressed": false,
      "param_names": [
        "d39"
      ],
      "name_kept_by": [],
      "type": "pipe",
      "path_sketch": 102,
      "path": [
        "w9"
      ],
      "diameter": "channel_dia + 3.1",
      "operation": "cut",
      "targets": [
        "BoreCutter"
      ]
    },
    {
      "id": 114,
      "name": "Pipe5",
      "suppressed": false,
      "param_names": [
        "d40"
      ],
      "name_kept_by": [],
      "type": "pipe",
      "path_sketch": 103,
      "path": [
        "w9"
      ],
      "diameter": "channel_dia + 3.1",
      "operation": "cut",
      "targets": [
        "BoreCutter"
      ]
    },
    {
      "id": 286,
      "name": "BossHexSketch",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [0.0, 0.0, -2.85],
          "x_dir": [1.0, 0.0, 0.0],
          "y_dir": [0.0, 1.0, 0.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [4.041451884327381, 0.0],
            "fixed": true,
            "exprs": {
              "x": "boss_hex_af / 1.7320508"
            }
          },
          {
            "id": "p2",
            "pos": [2.0207259421636903, 3.5],
            "fixed": true,
            "exprs": {
              "x": "boss_hex_af / 3.4641016",
              "y": "boss_hex_af / 2"
            }
          },
          {
            "id": "p3",
            "pos": [-2.0207259421636903, 3.5],
            "fixed": true,
            "exprs": {
              "x": "-boss_hex_af / 3.4641016",
              "y": "boss_hex_af / 2"
            }
          },
          {
            "id": "p4",
            "pos": [-4.041451884327381, 0.0],
            "fixed": true,
            "exprs": {
              "x": "-boss_hex_af / 1.7320508"
            }
          },
          {
            "id": "p5",
            "pos": [-2.0207259421636903, -3.5],
            "fixed": true,
            "exprs": {
              "x": "-boss_hex_af / 3.4641016",
              "y": "-boss_hex_af / 2"
            }
          },
          {
            "id": "p6",
            "pos": [2.0207259421636903, -3.5],
            "fixed": true,
            "exprs": {
              "x": "boss_hex_af / 3.4641016",
              "y": "-boss_hex_af / 2"
            }
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 287,
      "name": "BossHexExtrude",
      "suppressed": false,
      "body_names": [
        "BossPillar"
      ],
      "requested_body_names": [
        "BossPillar"
      ],
      "param_names": [
        "d41",
        "d42"
      ],
      "type": "extrude",
      "sketch": 286,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "8.5",
        "convention": "total_distance",
        "direction": "negative",
        "taper": "1.8"
      },
      "operation": "new_body"
    },
    {
      "id": 288,
      "name": "BossCyl",
      "suppressed": false,
      "param_names": [
        "d43",
        "d44"
      ],
      "participants": [
        "BossPillar"
      ],
      "name_kept_by": [],
      "type": "cylinder",
      "base": [0.0, 0.0, -3.5],
      "axis": [0.0, 0.0, 1.0],
      "radius": "boss_cyl_dia / 2",
      "height": "15.0",
      "operation": "join"
    },
    {
      "id": 289,
      "name": "MoveBoss2",
      "suppressed": false,
      "body_names": [
        "BossPillar2"
      ],
      "requested_body_names": [
        "BossPillar2"
      ],
      "param_names": [
        "d45",
        "d46",
        "d80",
        "d81"
      ],
      "type": "move",
      "bodies": [
        "BossPillar"
      ],
      "translate": [
        "-(hole_d1 + hole_pitch)",
        "0",
        "0"
      ],
      "rotate_axis": [1.0, 0.0, 0.0],
      "origin": [0.0, 0.0, 0.0],
      "angle": "-120",
      "copy": true,
      "copy_frames": [
        [
          [1.0, 0.0, 0.0, 0.0],
          [0.0, 1.0, 0.0, 0.0],
          [0.0, 0.0, 1.0, 0.0],
          [0.0, 0.0, 0.0, 1.0]
        ]
      ]
    },
    {
      "id": 290,
      "name": "MoveBoss3",
      "suppressed": false,
      "body_names": [
        "BossPillar3"
      ],
      "requested_body_names": [
        "BossPillar3"
      ],
      "param_names": [
        "d85",
        "d86",
        "d87",
        "d88"
      ],
      "type": "move",
      "bodies": [
        "BossPillar"
      ],
      "translate": [
        "-(hole_d1 + 2 * hole_pitch)",
        "0",
        "0"
      ],
      "rotate_axis": [1.0, 0.0, 0.0],
      "origin": [0.0, 0.0, 0.0],
      "angle": "120",
      "copy": true,
      "copy_frames": [
        [
          [1.0, 0.0, 0.0, 0.0],
          [0.0, 1.0, 0.0, 0.0],
          [0.0, 0.0, 1.0, 0.0],
          [0.0, 0.0, 0.0, 1.0]
        ]
      ]
    },
    {
      "id": 291,
      "name": "MoveBoss1",
      "suppressed": false,
      "param_names": [
        "d89",
        "d90",
        "d91"
      ],
      "type": "move",
      "bodies": [
        "BossPillar"
      ],
      "translate": [
        "-hole_d1",
        "0",
        "0"
      ]
    },
    {
      "id": 292,
      "name": "CombineBossCut",
      "suppressed": false,
      "name_kept_by": [],
      "type": "combine",
      "target": "BoreCutter",
      "tools": [
        "BossPillar",
        "BossPillar2",
        "BossPillar3"
      ],
      "operation": "cut",
      "keep_tools": false
    },
    {
      "id": 118,
      "name": "Combine4",
      "suppressed": false,
      "name_kept_by": [],
      "type": "combine",
      "target": "StealthBarEndCore",
      "tools": [
        "BoreCutter"
      ],
      "operation": "cut",
      "keep_tools": false
    },
    {
      "id": 122,
      "name": "RearKnotInner",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [-90.0, 0.0, 0.0],
          "x_dir": [0.0, 1.0, 0.0],
          "y_dir": [0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [0.0, 6.75],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-3.25, 6.75],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [3.25, 6.75],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [3.25, 12.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [-3.25, 12.0],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-0.0, -6.75],
            "fixed": false
          },
          {
            "id": "a2.start",
            "pos": [3.25, -6.75],
            "fixed": false
          },
          {
            "id": "a2.end",
            "pos": [-3.25, -6.75],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [3.25, -12.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [-3.25, -12.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l1",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 5,
            "b": 2,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 6,
            "a": 7,
            "b": 8,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 7,
            "b": 9,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 9,
            "b": 10,
            "construction": false
          },
          {
            "id": "l6",
            "type": "line",
            "a": 10,
            "b": 8,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "a": 2,
          "l": 6
        }
      }
    },
    {
      "id": 123,
      "name": "Extrude8",
      "suppressed": false,
      "param_names": [
        "d51"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 122,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "8",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "cut",
      "targets": [
        "StealthBarEndCore"
      ]
    },
    {
      "id": 304,
      "name": "RearKnotAllInternalFillet",
      "suppressed": false,
      "param_names": [
        "d92"
      ],
      "type": "fillet",
      "edges": [
        [-90.0, 0.0, 3.5],
        [-82.0, 0.0, 3.5],
        [-90.0, 0.0, -3.5],
        [-82.0, 0.0, -3.5]
      ],
      "radius": "0.35",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 120,
      "name": "Pipe6",
      "suppressed": false,
      "param_names": [
        "d49"
      ],
      "name_kept_by": [],
      "type": "pipe",
      "path_sketch": 102,
      "path": [
        "w9"
      ],
      "diameter": "channel_dia",
      "operation": "cut",
      "targets": [
        "StealthBarEndCore"
      ]
    },
    {
      "id": 121,
      "name": "Pipe7",
      "suppressed": false,
      "param_names": [
        "d50"
      ],
      "name_kept_by": [],
      "type": "pipe",
      "path_sketch": 103,
      "path": [
        "w9"
      ],
      "diameter": "channel_dia",
      "operation": "cut",
      "targets": [
        "StealthBarEndCore"
      ]
    },
    {
      "id": 305,
      "name": "RearKnotChannelEntryFillet",
      "suppressed": false,
      "param_names": [
        "d96"
      ],
      "type": "fillet",
      "edges": [
        [-82.0, 1.04, 6.27],
        [-82.0, 0.74, -6.13]
      ],
      "radius": "0.65",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 126,
      "name": "Cylinder9",
      "suppressed": false,
      "body_names": [
        "HoleCutter"
      ],
      "requested_body_names": [
        "HoleCutter"
      ],
      "param_names": [
        "d53",
        "d54"
      ],
      "type": "cylinder",
      "base": [0.0, 0.0, -12.0],
      "axis": [0.0, 0.0, 1.0],
      "radius": "bolt_dia / 2",
      "height": "24",
      "operation": "new_body"
    },
    {
      "id": 127,
      "name": "Cone1",
      "suppressed": false,
      "param_names": [
        "d55",
        "d56",
        "d57"
      ],
      "participants": [
        "HoleCutter"
      ],
      "name_kept_by": [],
      "type": "cone",
      "base": [
        0.0,
        0.0,
        "sleeve_r - (csk_dia - bolt_dia) / 2"
      ],
      "axis": [0.0, 0.0, 1.0],
      "radius": "bolt_dia / 2",
      "top_radius": "bolt_dia / 2 + 2.0",
      "height": "2",
      "operation": "join"
    },
    {
      "id": 128,
      "name": "HexSeatSketch",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [0.0, 0.0, -4.4],
          "x_dir": [1.0, 0.0, 0.0],
          "y_dir": [0.0, 1.0, 0.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [2.136196005336564, 0.0],
            "fixed": true,
            "exprs": {
              "x": "hex_af / 1.7320508"
            }
          },
          {
            "id": "p2",
            "pos": [1.068098002668282, 1.85],
            "fixed": true,
            "exprs": {
              "x": "hex_af / 3.4641016",
              "y": "hex_af / 2"
            }
          },
          {
            "id": "p3",
            "pos": [-1.068098002668282, 1.85],
            "fixed": true,
            "exprs": {
              "x": "-hex_af / 3.4641016",
              "y": "hex_af / 2"
            }
          },
          {
            "id": "p4",
            "pos": [-2.136196005336564, 0.0],
            "fixed": true,
            "exprs": {
              "x": "-hex_af / 1.7320508"
            }
          },
          {
            "id": "p5",
            "pos": [-1.068098002668282, -1.85],
            "fixed": true,
            "exprs": {
              "x": "-hex_af / 3.4641016",
              "y": "-hex_af / 2"
            }
          },
          {
            "id": "p6",
            "pos": [1.068098002668282, -1.85],
            "fixed": true,
            "exprs": {
              "x": "hex_af / 3.4641016",
              "y": "-hex_af / 2"
            }
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 129,
      "name": "Extrude10",
      "suppressed": false,
      "param_names": [
        "d58",
        "d59"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 128,
      "profiles": {
        "type": "curves",
        "loops": [
          [
            "l1",
            "l2",
            "l3",
            "l4",
            "l5",
            "l6"
          ]
        ],
        "sides": [
          [
            {
              "curve": "l1",
              "side": "left"
            },
            {
              "curve": "l2",
              "side": "left"
            },
            {
              "curve": "l3",
              "side": "left"
            },
            {
              "curve": "l4",
              "side": "left"
            },
            {
              "curve": "l5",
              "side": "left"
            },
            {
              "curve": "l6",
              "side": "left"
            }
          ]
        ]
      },
      "extent": {
        "distance": "8.0",
        "convention": "total_distance",
        "direction": "negative",
        "taper": "1.8"
      },
      "operation": "join",
      "targets": [
        "HoleCutter"
      ]
    },
    {
      "id": 130,
      "name": "HexChamfSketch",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [0.0, 0.0, -9.19],
          "x_dir": [1.0, 0.0, 0.0],
          "y_dir": [0.0, 1.0, 0.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [2.453739, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [1.226869, 2.125],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [-1.226869, 2.125],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [-2.453739, 0.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [-1.226869, -2.125],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [1.226869, -2.125],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "l": 6
        }
      }
    },
    {
      "id": 131,
      "name": "Extrude11",
      "suppressed": false,
      "param_names": [
        "d60",
        "d61"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 130,
      "profiles": {
        "type": "curves",
        "loops": [
          [
            "l1",
            "l2",
            "l3",
            "l4",
            "l5",
            "l6"
          ]
        ],
        "sides": [
          [
            {
              "curve": "l1",
              "side": "left"
            },
            {
              "curve": "l2",
              "side": "left"
            },
            {
              "curve": "l3",
              "side": "left"
            },
            {
              "curve": "l4",
              "side": "left"
            },
            {
              "curve": "l5",
              "side": "left"
            },
            {
              "curve": "l6",
              "side": "left"
            }
          ]
        ]
      },
      "extent": {
        "distance": "3",
        "convention": "total_distance",
        "direction": "negative",
        "taper": "45"
      },
      "operation": "join",
      "targets": [
        "HoleCutter"
      ]
    },
    {
      "id": 132,
      "name": "Move1",
      "suppressed": false,
      "body_names": [
        "HoleCutter2"
      ],
      "requested_body_names": [
        "HoleCutter2"
      ],
      "param_names": [
        "d62",
        "d63",
        "d64",
        "d65"
      ],
      "type": "move",
      "bodies": [
        "HoleCutter"
      ],
      "translate": [
        "-(hole_d1 + hole_pitch)",
        "0",
        "0"
      ],
      "rotate_axis": [1.0, 0.0, 0.0],
      "origin": [0.0, 0.0, 0.0],
      "angle": "-120",
      "copy": true,
      "copy_frames": [
        [
          [1.0, 0.0, 0.0, 0.0],
          [0.0, 1.0, 0.0, 0.0],
          [0.0, 0.0, 1.0, 0.0],
          [0.0, 0.0, 0.0, 1.0]
        ]
      ]
    },
    {
      "id": 133,
      "name": "Move2",
      "suppressed": false,
      "body_names": [
        "HoleCutter3"
      ],
      "requested_body_names": [
        "HoleCutter3"
      ],
      "param_names": [
        "d66",
        "d67",
        "d68",
        "d69"
      ],
      "type": "move",
      "bodies": [
        "HoleCutter"
      ],
      "translate": [
        "-(hole_d1 + 2 * hole_pitch)",
        "0",
        "0"
      ],
      "rotate_axis": [1.0, 0.0, 0.0],
      "origin": [0.0, 0.0, 0.0],
      "angle": "120",
      "copy": true,
      "copy_frames": [
        [
          [1.0, 0.0, 0.0, 0.0],
          [0.0, 1.0, 0.0, 0.0],
          [0.0, 0.0, 1.0, 0.0],
          [0.0, 0.0, 0.0, 1.0]
        ]
      ]
    },
    {
      "id": 134,
      "name": "Move3",
      "suppressed": false,
      "param_names": [
        "d70",
        "d71",
        "d72"
      ],
      "type": "move",
      "bodies": [
        "HoleCutter"
      ],
      "translate": [
        "-hole_d1",
        "0",
        "0"
      ]
    },
    {
      "id": 135,
      "name": "Combine5",
      "suppressed": false,
      "name_kept_by": [],
      "type": "combine",
      "target": "StealthBarEndCore",
      "tools": [
        "HoleCutter",
        "HoleCutter2",
        "HoleCutter3"
      ],
      "operation": "cut",
      "keep_tools": false
    },
    {
      "id": 194,
      "name": "KnobProfileV7",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [30.85, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [45.9, 0.0],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [37.55, 0.0],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [36.65, 8.301355311032049],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [36.65, 6.9383],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [37.90001449107157, -0.000011617141854233234],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 3,
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 6,
            "a": 5,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "a": 2,
          "l": 2
        }
      }
    },
    {
      "id": 195,
      "name": "KnobRevolveV7",
      "suppressed": false,
      "body_names": [
        "BarEndKnob"
      ],
      "requested_body_names": [
        "BarEndKnob"
      ],
      "param_names": [
        "d4"
      ],
      "type": "revolve",
      "sketch": 194,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "line",
        "origin": [0.0, 0.0, 0.0],
        "dir": [1.0, 0.0, 0.0]
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true,
      "join_profile_curves": true
    },
    {
      "id": 198,
      "name": "KnobOuterLipFillet",
      "suppressed": false,
      "param_names": [
        "d11"
      ],
      "type": "fillet",
      "edges": [
        [36.65, 0.0, 8.301355311032049]
      ],
      "radius": "0.85",
      "body": "BarEndKnob",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 199,
      "name": "KnobInnerNeckFillet",
      "suppressed": false,
      "param_names": [
        "d12"
      ],
      "type": "fillet",
      "edges": [
        [36.65, 0.0, 6.9383]
      ],
      "radius": "0.40",
      "body": "BarEndKnob",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 141,
      "name": "KnobUChan",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XY"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [28.949501, 5.420411],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [36.557953, 2.948275],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [35.60000013402278, -0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [36.557953, -2.948275],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [28.949501, -5.420411],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 3,
            "a": 4,
            "b": 2,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          }
        ],
        "constraints": [],
        "wires_joined": true,
        "counters": {
          "w": 8
        },
        "view": {
          "three_d": true,
          "no_plane_chosen": true
        }
      }
    },
    {
      "id": 142,
      "name": "Pipe8",
      "suppressed": false,
      "param_names": [
        "d76"
      ],
      "name_kept_by": [],
      "type": "pipe",
      "path_sketch": 141,
      "path": [
        "l1",
        "a1",
        "l2"
      ],
      "diameter": "channel_dia",
      "operation": "cut",
      "targets": [
        "BarEndKnob"
      ]
    },
    {
      "id": 189,
      "name": "KnobSocketRimFilletNew",
      "suppressed": false,
      "param_names": [
        "d95"
      ],
      "type": "fillet",
      "edges": [
        [36.4, 8.26, 0.0]
      ],
      "radius": "0.85",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 203,
      "name": "RearUTurnPath",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [0.0, 0.0, 0.0],
          "x_dir": [1.0, 0.0, 0.0],
          "y_dir": [-0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [-88.5, 6.25],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-90.0, 6.25],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [-90.0, 0.0],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [-90.0, -6.25],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [-88.5, -6.25],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 3,
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {}
      }
    },
    {
      "id": 206,
      "name": "RearUTurnArch",
      "suppressed": false,
      "param_names": [
        "d14"
      ],
      "participants": [
        "StealthBarEndCore"
      ],
      "name_kept_by": [],
      "type": "pipe",
      "path_sketch": 203,
      "path": [
        "a1"
      ],
      "diameter": "7.3",
      "operation": "join"
    },
    {
      "id": 207,
      "name": "RearUTurnCut",
      "suppressed": false,
      "param_names": [
        "d25"
      ],
      "name_kept_by": [],
      "type": "pipe",
      "path_sketch": 203,
      "path": [
        "l1",
        "a1",
        "l2"
      ],
      "diameter": "4.2",
      "operation": "cut",
      "targets": [
        "StealthBarEndCore"
      ]
    },
    {
      "id": 208,
      "name": "KnobSocketBoreMouthFillet",
      "suppressed": false,
      "param_names": [
        "d13"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.0, -11.96367767805787, -11.924313587693353],
          "max": [43.178035914406685, 11.96367767805787, 52.07428186579641]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.0, -11.96367767805787, -11.924313587693353],
          "max": [43.178035914406685, 11.96367767805787, 52.07428186579641]
        }
      ],
      "edge_names": [
        "F120:side|F13:side",
        "F121:side#[F180:start]|F13:side"
      ],
      "type": "fillet",
      "edges": [
        [32.45, 4.283, -2.1],
        [32.45, -4.283, -2.1]
      ],
      "radius": "0.7",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 280,
      "name": "SpoolPipeFullLoopFillet",
      "suppressed": false,
      "param_names": [
        "d73"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.0, -11.96367767805787, -11.924313587693353],
          "max": [43.17800000000001, 11.96367767805787, 52.07428139066329]
        }
      ],
      "edge_names": [
        "F251:side:c1#2|F25:side#[F251:side:a1,F251:side:c1,F251:start,F271:blend(F251:side:a1|F251:start),F271:blend(F251:side:c1|F251:start),F8:side:l5]"
      ],
      "type": "fillet",
      "edges": [
        [7.7, 1.53, -7.5]
      ],
      "radius": "0.7",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 281,
      "name": "SpoolPipeFullLoopFilletNeg",
      "suppressed": false,
      "param_names": [
        "d74"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.0, -11.96367767805787, -11.924313587693353],
          "max": [43.17800000000001, 11.96367767805787, 52.07428139066329]
        }
      ],
      "edge_names": [
        "F251:side:c1#1|F25:side#[F251:side:a1,F251:side:c1,F251:start,F271:blend(F251:side:a1|F251:start),F271:blend(F251:side:c1|F251:start),F8:side:l5]"
      ],
      "type": "fillet",
      "edges": [
        [7.7, -1.53, -7.5]
      ],
      "radius": "0.7",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 282,
      "name": "SpoolPostRimFilletClean",
      "suppressed": false,
      "param_names": [
        "d75"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.0, -11.96367767805787, -11.924313587693353],
          "max": [43.17800000000001, 11.96367767805787, 52.07428139066329]
        }
      ],
      "edge_names": [
        "F180:side:s1#[F251:side:c1]|F251:side:c1#2"
      ],
      "type": "fillet",
      "edges": [
        [13.5, 6.0, -11.4]
      ],
      "radius": "0.6",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 283,
      "name": "SpoolOuterRimFilletClean",
      "suppressed": false,
      "param_names": [
        "d77"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.0, -11.96367767805787, -11.924313587693353],
          "max": [43.17800000000001, 11.96367767805787, 52.07428139066329]
        }
      ],
      "edge_names": [
        "F180:side:s1#[F180:end,F180:start,F186:blend(F6:side:s1|F8:side:l3),F186:blend(F6:side:s1|F8:side:l6),F186:blend(F6:side:s2|F8:side:l3),F186:blend(F6:side:s2|F8:side:l6),F251:side:a1,F251:side:a2,F251:side:l1,F251:side:l2,F6:side:s1,F6:side:s2,F8:side:l3,F8:side:l6]|F251:side:a1#[F270:blend(F251:side:a1|F251:side:l2)]"
      ],
      "type": "fillet",
      "edges": [
        [13.59, 8.0, -10.95]
      ],
      "radius": "0.65",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 294,
      "name": "BossCylBoreRootFillet",
      "suppressed": false,
      "param_names": [
        "d93"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.0, -11.96367767805787, -11.924313587693353],
          "max": [43.17800000000001, 11.96367767805787, 52.07428139066329]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.0, -11.96367767805787, -11.924313587693353],
          "max": [43.17800000000001, 11.96367767805787, 52.07428139066329]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.0, -11.96367767805787, -11.924313587693353],
          "max": [43.17800000000001, 11.96367767805787, 52.07428139066329]
        }
      ],
      "edge_names": [
        "F112:side#[F112:bottom,F112:top]#1|F288:side",
        "F112:side#[F112:bottom,F112:top]#2|F288:side@F289.1",
        "F112:side#[F112:bottom,F112:top]#1|F288:side@F290.1"
      ],
      "type": "fillet",
      "edges": [
        [-16.17, -1.52, 6.78],
        [-30.17, 6.63, -2.07],
        [-44.17, -5.11, -4.71]
      ],
      "radius": "1",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 295,
      "name": "BossCylHexStepFillet",
      "suppressed": false,
      "param_names": [
        "d94"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.0, -11.96367767805787, -11.924313587693353],
          "max": [43.17800000000001, 11.96367767805787, 52.07428139066329]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.0, -11.96367767805787, -11.924313587693353],
          "max": [43.17800000000001, 11.96367767805787, 52.07428139066329]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.0, -11.96367767805787, -11.924313587693353],
          "max": [43.17800000000001, 11.96367767805787, 52.07428139066329]
        }
      ],
      "edge_names": [
        "F287:start|F288:side",
        "F287:start@F289.1|F288:side@F289.1",
        "F287:start@F290.1|F288:side@F290.1"
      ],
      "type": "fillet",
      "edges": [
        [-16.17, -1.52, -2.85],
        [-30.17, -1.71, 2.75],
        [-44.17, 3.23, 0.1]
      ],
      "radius": "0.8",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 306,
      "name": "RearUTurnMouthFillet",
      "suppressed": false,
      "param_names": [
        "d97"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.0, -11.96367767805787, -11.924313587693353],
          "max": [43.17800000000001, 11.96367767805787, 52.07428139066329]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.0, -11.96367767805787, -11.924313587693353],
          "max": [43.17800000000001, 11.96367767805787, 52.07428139066329]
        }
      ],
      "edge_names": [
        "F123:start#[F123:side:a1,F123:side:l1,F123:side:l3]|F207:side",
        "F123:start#[F123:side:a2,F123:side:l4,F123:side:l6]|F207:side"
      ],
      "type": "fillet",
      "edges": [
        [-90.0, 2.1, 6.25],
        [-90.0, 2.1, -6.25]
      ],
      "radius": "0.28",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 307,
      "name": "RearBoreRimFillet",
      "suppressed": false,
      "param_names": [
        "d98"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.0, -11.96367767805787, -11.924313587693353],
          "max": [43.17800000000001, 11.96367767805787, 52.07428139066329]
        }
      ],
      "edge_names": [
        "F11:side:l1|F11:side:l16"
      ],
      "type": "fillet",
      "edges": [
        [-100.0, -7.0, 0.0]
      ],
      "radius": "0.6",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 309,
      "name": "RearKnotAndChannelLipChamfer",
      "suppressed": false,
      "param_names": [
        "d99"
      ],
      "edge_refs": [
        {
          "dir": [1.0, 5.551115123125783e-17, 2.220446049250313e-16],
          "min": [-100.00000000000001, -11.96367767805787, -11.924313587693353],
          "max": [43.17800000000001, 11.96367767805787, 52.07428139066329]
        },
        {
          "dir": [1.0, 5.551115123125783e-17, -2.220446049250313e-16],
          "min": [-100.00000000000001, -11.96367767805787, -11.924313587693353],
          "max": [43.17800000000001, 11.96367767805787, 52.07428139066329]
        }
      ],
      "edge_names": [
        "F11:side:l7|F123:side:l1",
        "F11:side:l7|F123:side:l4"
      ],
      "type": "chamfer",
      "edges": [
        [-86.0, 3.25, 9.4],
        [-86.0, 3.25, -9.4]
      ],
      "distance": "1.50",
      "body": "StealthBarEndCore",
      "measure": "exact"
    },
    {
      "id": 310,
      "name": "HornPocketOuterRimFillet",
      "suppressed": false,
      "param_names": [
        "d79"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.96367767805787, -11.924313587693353],
          "max": [43.178035914406685, 11.96367767805787, 52.07428186579641]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.96367767805787, -11.924313587693353],
          "max": [43.178035914406685, 11.96367767805787, 52.07428186579641]
        }
      ],
      "edge_names": [
        "F20:side:l1|F6:side:s1",
        "F22:side:l1|F6:side:s2"
      ],
      "type": "fillet",
      "edges": [
        [14.703, 8.976, 9.4],
        [14.703, -8.959, 9.4]
      ],
      "radius": "0.85",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 311,
      "name": "HornBarrelRootFillet",
      "suppressed": false,
      "param_names": [
        "d82"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.96367767805787, -11.924313587693353],
          "max": [43.178035914406685, 11.96367767805787, 52.07428186579641]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.96367767805787, -11.924313587693353],
          "max": [43.178035914406685, 11.96367767805787, 52.07428186579641]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.96367767805787, -11.924313587693353],
          "max": [43.178035914406685, 11.96367767805787, 52.07428186579641]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.96367767805787, -11.924313587693353],
          "max": [43.178035914406685, 11.96367767805787, 52.07428186579641]
        }
      ],
      "edge_names": [
        "F180:side:s1#[F180:end,F180:start,F186:blend(F6:side:s1|F8:side:l3),F186:blend(F6:side:s1|F8:side:l6),F186:blend(F6:side:s2|F8:side:l3),F186:blend(F6:side:s2|F8:side:l6),F251:side:a1,F251:side:a2,F251:side:l1,F251:side:l2,F6:side:s1,F6:side:s2,F8:side:l3,F8:side:l6]|F6:side:s1",
        "F180:side:s1#[F180:end,F180:start,F186:blend(F6:side:s1|F8:side:l3),F186:blend(F6:side:s1|F8:side:l6),F186:blend(F6:side:s2|F8:side:l3),F186:blend(F6:side:s2|F8:side:l6),F251:side:a1,F251:side:a2,F251:side:l1,F251:side:l2,F6:side:s1,F6:side:s2,F8:side:l3,F8:side:l6]|F6:side:s2",
        "F180:side:s1#[F180:end,F180:start,F186:blend(F6:side:s1|F8:side:l3),F186:blend(F6:side:s1|F8:side:l6),F186:blend(F6:side:s2|F8:side:l3),F186:blend(F6:side:s2|F8:side:l6),F251:side:a1,F251:side:a2,F251:side:l1,F251:side:l2,F6:side:s1,F6:side:s2,F8:side:l3,F8:side:l6]|F8:side:l3~2",
        "F180:side:s1#[F180:end,F180:start,F186:blend(F6:side:s1|F8:side:l3),F186:blend(F6:side:s1|F8:side:l6),F186:blend(F6:side:s2|F8:side:l3),F186:blend(F6:side:s2|F8:side:l6),F251:side:a1,F251:side:a2,F251:side:l1,F251:side:l2,F6:side:s1,F6:side:s2,F8:side:l3,F8:side:l6]|F8:side:l6~2"
      ],
      "type": "fillet",
      "edges": [
        [13.676, 9.022, 7.695],
        [13.636, -9.02, 7.701],
        [25.175, 3.293, 9.966],
        [3.39, 3.555, 11.306]
      ],
      "radius": "1.5",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 312,
      "name": "KnobChannelMouthFillet",
      "suppressed": false,
      "param_names": [
        "d100"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [30.849999999999966, -8.349999999999982, -8.350000000000001],
          "max": [45.900000000000006, 8.349999999999982, 8.349999999999962]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [30.849999999999966, -8.349999999999982, -8.350000000000001],
          "max": [45.900000000000006, 8.349999999999982, 8.349999999999962]
        }
      ],
      "edge_names": [
        "F142:side#[F195:side:a2]#2|F195:side:a2",
        "F142:side#[F195:side:a2]#1|F195:side:a2"
      ],
      "type": "fillet",
      "edges": [
        [31.29, 2.452, 0.0],
        [31.29, -2.452, 0.0]
      ],
      "radius": "0.78",
      "body": "BarEndKnob",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 313,
      "name": "FrontBoreChannelFillet",
      "suppressed": false,
      "param_names": [
        "d15"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.96367767805787, -11.924313587693353],
          "max": [43.178035914406685, 11.96367767805787, 52.07428186579641]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.96367767805787, -11.924313587693353],
          "max": [43.178035914406685, 11.96367767805787, 52.07428186579641]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.96367767805787, -11.924313587693353],
          "max": [43.178035914406685, 11.96367767805787, 52.07428186579641]
        }
      ],
      "edge_names": [
        "F112:top|F114:side",
        "F112:top|F113:side#2",
        "F112:top|F113:side#1"
      ],
      "type": "fillet",
      "edges": [
        [-10.2, -4.47, 0.0],
        [-10.2, 4.93, 1.78],
        [-10.2, 4.93, -1.79]
      ],
      "radius": "1.20",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "tangent_chain": false,
      "overflow": "keep_edges"
    },
    {
      "id": 316,
      "name": "Remove1",
      "suppressed": false,
      "type": "remove",
      "bodies": [
        "BarEndKnob"
      ]
    },
    {
      "id": 317,
      "name": "TrimMainHeadAtX0",
      "suppressed": false,
      "param_names": [
        "d20",
        "d21",
        "d83"
      ],
      "participants": [
        "StealthBarEndCore"
      ],
      "name_kept_by": [],
      "type": "box",
      "corner": [0.0, -25.0, -25.0],
      "length": "120",
      "width": "50",
      "height": "90",
      "operation": "cut"
    },
    {
      "id": 318,
      "name": "CollarTiePlugProfile",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [-1.2, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-1.2, 5.5],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [2.0, 5.5],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [2.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "l": 4
        }
      }
    },
    {
      "id": 319,
      "name": "CollarTiePlugRevolve",
      "suppressed": false,
      "param_names": [
        "d47"
      ],
      "name_kept_by": [],
      "type": "revolve",
      "sketch": 318,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "world",
        "axis": "X"
      },
      "angle": "360",
      "operation": "join",
      "targets": [
        "StealthBarEndCore"
      ],
      "convention": "sketch_normal",
      "join_profile_arcs": true,
      "join_profile_curves": true
    },
    {
      "id": 320,
      "name": "TubeHornMaskSk0",
      "suppressed": false,
      "param_names": [
        "d48"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "YZ"
        },
        "distance": "-0.5"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-11.85, 0.0],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [11.85, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-11.85, 0.34999999999999964],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-0.3500000000000034, 0.35000000000000286],
            "fixed": false
          },
          {
            "id": "a2.start",
            "pos": [-0.34999999999999964, 11.85],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [0.34999999999999964, 11.85],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [0.3500000000000028, 0.35000000000000336],
            "fixed": false
          },
          {
            "id": "a3.start",
            "pos": [11.85, 0.34999999999999964],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 5,
            "a": 6,
            "b": 4,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 8,
            "a": 9,
            "b": 7,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 9,
            "b": 3,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "a": 3,
          "k": 1,
          "l": 3
        }
      }
    },
    {
      "id": 321,
      "name": "TubeHornMaskSk1",
      "suppressed": false,
      "param_names": [
        "d84"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "YZ"
        },
        "distance": "0"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-11.85, 0.0],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [11.85, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-11.85, 0.34999999999999964],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-0.3500000000000034, 0.35000000000000286],
            "fixed": false
          },
          {
            "id": "a2.start",
            "pos": [-0.34999999999999964, 11.85],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [0.34999999999999964, 11.85],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [0.3500000000000028, 0.35000000000000336],
            "fixed": false
          },
          {
            "id": "a3.start",
            "pos": [11.85, 0.34999999999999964],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 5,
            "a": 6,
            "b": 4,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 8,
            "a": 9,
            "b": 7,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 9,
            "b": 3,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "a": 3,
          "k": 1,
          "l": 3
        }
      }
    },
    {
      "id": 322,
      "name": "TubeHornMaskSk2",
      "suppressed": false,
      "param_names": [
        "d101"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "YZ"
        },
        "distance": "0.3"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-11.85, 0.0],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [11.85, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-11.85, 0.34999999999999964],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-0.3500000000000034, 0.35000000000000286],
            "fixed": false
          },
          {
            "id": "a2.start",
            "pos": [-0.34999999999999964, 11.85],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [0.34999999999999964, 11.85],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [0.3500000000000028, 0.35000000000000336],
            "fixed": false
          },
          {
            "id": "a3.start",
            "pos": [11.85, 0.34999999999999964],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 5,
            "a": 6,
            "b": 4,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 8,
            "a": 9,
            "b": 7,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 9,
            "b": 3,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "a": 3,
          "k": 1,
          "l": 3
        }
      }
    },
    {
      "id": 323,
      "name": "TubeHornMaskSk3",
      "suppressed": false,
      "param_names": [
        "d102"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "YZ"
        },
        "distance": "2"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-11.77682119205298, 0.0],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [11.77682119205298, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-11.77682119205298, 0.42317880794701956],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-0.35000000000000153, 0.4231788079470208],
            "fixed": false
          },
          {
            "id": "a2.start",
            "pos": [-0.34999999999999964, 11.85],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [0.34999999999999964, 11.85],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [0.35000000000000153, 0.4231788079470203],
            "fixed": false
          },
          {
            "id": "a3.start",
            "pos": [11.77682119205298, 0.42317880794701956],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 5,
            "a": 6,
            "b": 4,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 8,
            "a": 9,
            "b": 7,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 9,
            "b": 3,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "a": 3,
          "k": 1,
          "l": 3
        }
      }
    },
    {
      "id": 324,
      "name": "TubeHornMaskSk4",
      "suppressed": false,
      "param_names": [
        "d103"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "YZ"
        },
        "distance": "4.5"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-11.669205298013244, 0.0],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [11.669205298013244, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-11.669205298013244, 0.5307947019867552],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-0.35000000000000064, 0.5307947019867548],
            "fixed": false
          },
          {
            "id": "a2.start",
            "pos": [-0.34999999999999964, 11.85],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [0.34999999999999964, 11.85],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [0.35000000000000114, 0.5307947019867553],
            "fixed": false
          },
          {
            "id": "a3.start",
            "pos": [11.669205298013244, 0.5307947019867552],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 5,
            "a": 6,
            "b": 4,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 8,
            "a": 9,
            "b": 7,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 9,
            "b": 3,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "a": 3,
          "k": 1,
          "l": 3
        }
      }
    },
    {
      "id": 325,
      "name": "TubeHornMaskSk5",
      "suppressed": false,
      "param_names": [
        "d104"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "YZ"
        },
        "distance": "7.5"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-11.540066225165562, 0.0],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [11.540066225165562, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-11.540066225165562, 1.3106759533781283],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-0.778868831712229, 1.3106759533781256],
            "fixed": false
          },
          {
            "id": "a2.start",
            "pos": [-0.778868831712229, 12.071873346831461],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [0.778868831712229, 12.071873346831461],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [0.7788688317122279, 1.3106759533781258],
            "fixed": false
          },
          {
            "id": "a3.start",
            "pos": [11.540066225165562, 1.3106759533781283],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 5,
            "a": 6,
            "b": 4,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 8,
            "a": 9,
            "b": 7,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 9,
            "b": 3,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "a": 3,
          "k": 1,
          "l": 3
        }
      }
    },
    {
      "id": 326,
      "name": "TubeHornMaskSk6",
      "suppressed": false,
      "param_names": [
        "d105"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "YZ"
        },
        "distance": "10.5"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-11.41092715231788, 0.0],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [11.41092715231788, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-11.41092715231788, 3.998912005186261],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-1.9844999323946941, 3.9989120051862628],
            "fixed": false
          },
          {
            "id": "a2.start",
            "pos": [-1.9844999323946926, 13.425339225109449],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [1.9844999323946926, 13.425339225109449],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [1.984499932394695, 3.9989120051862637],
            "fixed": false
          },
          {
            "id": "a3.start",
            "pos": [11.41092715231788, 3.998912005186261],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 5,
            "a": 6,
            "b": 4,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 8,
            "a": 9,
            "b": 7,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 9,
            "b": 3,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "a": 3,
          "k": 1,
          "l": 3
        }
      }
    },
    {
      "id": 327,
      "name": "TubeHornMaskSk7",
      "suppressed": false,
      "param_names": [
        "d106"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "YZ"
        },
        "distance": "13.5"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-11.281788079470198, 0.0],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [11.281788079470198, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-11.281788079470198, 9.251963103122046],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-3.4408940397351, 9.25196310312205],
            "fixed": false
          },
          {
            "id": "a2.start",
            "pos": [-3.440894039735099, 17.092857142857145],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [3.440894039735099, 17.092857142857145],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [3.4408940397351016, 9.251963103122048],
            "fixed": false
          },
          {
            "id": "a3.start",
            "pos": [11.281788079470198, 9.251963103122046],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 5,
            "a": 6,
            "b": 4,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 8,
            "a": 9,
            "b": 7,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 9,
            "b": 3,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "a": 3,
          "k": 1,
          "l": 3
        }
      }
    },
    {
      "id": 328,
      "name": "TubeHornMaskSk8",
      "suppressed": false,
      "param_names": [
        "d107"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "YZ"
        },
        "distance": "16.5"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-11.152649006622516, 0.0],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [11.152649006622516, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-11.152649006622516, 16.02432208237395],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-4.841256803282191, 16.024322082373953],
            "fixed": false
          },
          {
            "id": "a2.start",
            "pos": [-4.841256803282178, 22.33571428571429],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [4.841256803282178, 22.33571428571429],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [4.841256803282188, 16.024322082373953],
            "fixed": false
          },
          {
            "id": "a3.start",
            "pos": [11.152649006622516, 16.02432208237395],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 5,
            "a": 6,
            "b": 4,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 8,
            "a": 9,
            "b": 7,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 9,
            "b": 3,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "a": 3,
          "k": 1,
          "l": 3
        }
      }
    },
    {
      "id": 329,
      "name": "TubeHornMaskSk9",
      "suppressed": false,
      "param_names": [
        "d108"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "YZ"
        },
        "distance": "19.5"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-11.023509933774834, 0.0],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [11.023509933774834, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-11.023509933774834, 22.33092638625979],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-5.900989262219883, 22.3309263862598],
            "fixed": false
          },
          {
            "id": "a2.start",
            "pos": [-5.900989262219867, 27.453447057814756],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [5.900989262219867, 27.453447057814756],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [5.900989262219871, 22.330926386259794],
            "fixed": false
          },
          {
            "id": "a3.start",
            "pos": [11.023509933774834, 22.33092638625979],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 5,
            "a": 6,
            "b": 4,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 8,
            "a": 9,
            "b": 7,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 9,
            "b": 3,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "a": 3,
          "k": 1,
          "l": 3
        }
      }
    },
    {
      "id": 330,
      "name": "TubeHornMaskSk10",
      "suppressed": false,
      "param_names": [
        "d109"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "YZ"
        },
        "distance": "22.5"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-10.894370860927152, 0.0],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [10.894370860927152, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-10.894370860927152, 25.23386767780659],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-6.41295714265267, 25.233867677806593],
            "fixed": false
          },
          {
            "id": "a2.start",
            "pos": [-6.412957142652666, 29.715281396081075],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [6.412957142652666, 29.715281396081075],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [6.412957142652662, 25.233867677806586],
            "fixed": false
          },
          {
            "id": "a3.start",
            "pos": [10.894370860927152, 25.23386767780659],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 5,
            "a": 6,
            "b": 4,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 8,
            "a": 9,
            "b": 7,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 9,
            "b": 3,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "a": 3,
          "k": 1,
          "l": 3
        }
      }
    },
    {
      "id": 331,
      "name": "TubeHornMaskSk11",
      "suppressed": false,
      "param_names": [
        "d110"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "YZ"
        },
        "distance": "25.5"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-10.76523178807947, 0.0],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [10.76523178807947, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-10.76523178807947, 25.799999999999997],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-6.365231788079431, 25.79999999999999],
            "fixed": false
          },
          {
            "id": "a2.start",
            "pos": [-6.36523178807947, 30.2],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [6.36523178807947, 30.2],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [6.365231788079436, 25.8],
            "fixed": false
          },
          {
            "id": "a3.start",
            "pos": [10.76523178807947, 25.799999999999997],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 5,
            "a": 6,
            "b": 4,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 8,
            "a": 9,
            "b": 7,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 9,
            "b": 3,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "a": 3,
          "k": 1,
          "l": 3
        }
      }
    },
    {
      "id": 332,
      "name": "TubeHornMaskSk12",
      "suppressed": false,
      "param_names": [
        "d111"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "YZ"
        },
        "distance": "29.5"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-10.593046357615894, 0.0],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [10.593046357615894, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-10.593046357615894, 25.799999999999997],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-6.193046357615855, 25.799999999999976],
            "fixed": false
          },
          {
            "id": "a2.start",
            "pos": [-6.193046357615893, 30.2],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [6.193046357615893, 30.2],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [6.193046357615855, 25.799999999999976],
            "fixed": false
          },
          {
            "id": "a3.start",
            "pos": [10.593046357615894, 25.799999999999997],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 5,
            "a": 6,
            "b": 4,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 8,
            "a": 9,
            "b": 7,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 9,
            "b": 3,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "a": 3,
          "k": 1,
          "l": 3
        }
      }
    },
    {
      "id": 333,
      "name": "TubeHornMaskSk13",
      "suppressed": false,
      "param_names": [
        "d112"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "YZ"
        },
        "distance": "34"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-10.39933774834437, 0.0],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [10.39933774834437, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-10.39933774834437, 25.799999999999997],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-5.999337748344344, 25.79999999999998],
            "fixed": false
          },
          {
            "id": "a2.start",
            "pos": [-5.99933774834437, 30.2],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [5.99933774834437, 30.2],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [5.999337748344359, 25.799999999999965],
            "fixed": false
          },
          {
            "id": "a3.start",
            "pos": [10.39933774834437, 25.799999999999997],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 5,
            "a": 6,
            "b": 4,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 8,
            "a": 9,
            "b": 7,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 9,
            "b": 3,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "a": 3,
          "k": 1,
          "l": 3
        }
      }
    },
    {
      "id": 334,
      "name": "TubeHornMaskSk14",
      "suppressed": false,
      "param_names": [
        "d113"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "YZ"
        },
        "distance": "38.5"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-10.205629139072848, 0.0],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [10.205629139072848, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-10.205629139072848, 25.799999999999997],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-5.8056291390728365, 25.79999999999998],
            "fixed": false
          },
          {
            "id": "a2.start",
            "pos": [-5.805629139072847, 30.2],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [5.805629139072847, 30.2],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [5.805629139072829, 25.799999999999994],
            "fixed": false
          },
          {
            "id": "a3.start",
            "pos": [10.205629139072848, 25.799999999999997],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 5,
            "a": 6,
            "b": 4,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 8,
            "a": 9,
            "b": 7,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 9,
            "b": 3,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "a": 3,
          "k": 1,
          "l": 3
        }
      }
    },
    {
      "id": 335,
      "name": "TubeHornMaskSk15",
      "suppressed": false,
      "param_names": [
        "d114"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "YZ"
        },
        "distance": "42.5"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-10.033443708609273, 0.0],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [10.033443708609273, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-10.033443708609273, 25.799999999999997],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-5.633443708609262, 25.799999999999994],
            "fixed": false
          },
          {
            "id": "a2.start",
            "pos": [-5.633443708609272, 30.2],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [5.633443708609272, 30.2],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [5.633443708609262, 25.799999999999994],
            "fixed": false
          },
          {
            "id": "a3.start",
            "pos": [10.033443708609273, 25.799999999999997],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 5,
            "a": 6,
            "b": 4,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 8,
            "a": 9,
            "b": 7,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 9,
            "b": 3,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "a": 3,
          "k": 1,
          "l": 3
        }
      }
    },
    {
      "id": 336,
      "name": "TubeHornMaskSk16",
      "suppressed": false,
      "param_names": [
        "d115"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "YZ"
        },
        "distance": "45.6"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [-9.9, 0.0],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [9.9, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-9.9, 25.799999999999997],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [-5.499999999999963, 25.799999999999976],
            "fixed": false
          },
          {
            "id": "a2.start",
            "pos": [-5.5, 30.2],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [5.5, 30.2],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [5.499999999999977, 25.799999999999976],
            "fixed": false
          },
          {
            "id": "a3.start",
            "pos": [9.9, 25.799999999999997],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 5,
            "a": 6,
            "b": 4,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 8,
            "a": 9,
            "b": 7,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 9,
            "b": 3,
            "construction": false
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "a": 3,
          "k": 1,
          "l": 3
        }
      }
    },
    {
      "id": 337,
      "name": "CoreTubeToHornMaskLoft",
      "suppressed": false,
      "body_names": [
        "MiniHornBlank"
      ],
      "requested_body_names": [
        "MiniHornBlank"
      ],
      "type": "loft",
      "sections": [
        {
          "sketch": 320,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 321,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 322,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 323,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 324,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 325,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 326,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 327,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 328,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 329,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 330,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 331,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 332,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 333,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 334,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 335,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 336,
          "profiles": {
            "type": "all"
          }
        }
      ],
      "operation": "new_body",
      "measured_spacing": true
    },
    {
      "id": 338,
      "name": "NoseDomeCapSketch",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [45.6, -8.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [55.5, -8.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [55.5, -25.8],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [51.10000000000015, -25.800000000000153],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [51.1, -30.2],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [45.6, -30.2],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 4,
            "a": 5,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "a": 1,
          "l": 4
        }
      }
    },
    {
      "id": 339,
      "name": "NoseDomeCapRevolve",
      "suppressed": false,
      "body_names": [
        "NoseDomeCapTmp"
      ],
      "requested_body_names": [
        "NoseDomeCapTmp"
      ],
      "param_names": [
        "d116"
      ],
      "type": "revolve",
      "sketch": 338,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "line",
        "origin": [45.6, 0.0, 0.0],
        "dir": [0.0, 0.0, 1.0]
      },
      "angle": "360",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true,
      "join_profile_curves": true
    },
    {
      "id": 340,
      "name": "NoseDomeKeepFront",
      "suppressed": false,
      "param_names": [
        "d117",
        "d118",
        "d119"
      ],
      "participants": [
        "NoseDomeCapTmp"
      ],
      "type": "box",
      "corner": [45.4, -13.0, 6.0],
      "length": "14",
      "width": "26",
      "height": "28",
      "operation": "intersect"
    },
    {
      "id": 341,
      "name": "JoinNoseDomeCap",
      "suppressed": false,
      "name_kept_by": [],
      "type": "combine",
      "target": "MiniHornBlank",
      "tools": [
        "NoseDomeCapTmp"
      ],
      "operation": "join",
      "keep_tools": false
    },
    {
      "id": 342,
      "name": "MiniHornProfile",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, -34.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [58.0, -34.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [58.0, -15.608566487163529],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [23.239875892730275, -4.366217910050189],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [23.541452984253226, -3.4337742077985998],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [22.681198234295117, -2.964347147250807],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [14.499999999999984, 1.499999999999997],
            "fixed": false
          },
          {
            "id": "a2.end",
            "pos": [17.8399892897622, 10.20096957495392],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [10.12, 10.18],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [0.0, 11.85],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 5,
            "a": 6,
            "b": 4,
            "construction": false,
            "reversed": true
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 7,
            "a": 6,
            "b": 8,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 8,
            "b": 9,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 9,
            "b": 10,
            "construction": false
          },
          {
            "id": "l6",
            "type": "line",
            "a": 10,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "a": 2,
          "l": 6
        }
      }
    },
    {
      "id": 343,
      "name": "MiniHornXZClip",
      "suppressed": false,
      "param_names": [
        "d120"
      ],
      "type": "extrude",
      "sketch": 342,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "28",
        "convention": "total_distance",
        "direction": "symmetric"
      },
      "operation": "intersect",
      "targets": [
        "MiniHornBlank"
      ]
    },
    {
      "id": 344,
      "name": "JoinMiniHornToCore",
      "suppressed": false,
      "name_kept_by": [],
      "type": "combine",
      "target": "StealthBarEndCore",
      "tools": [
        "MiniHornBlank"
      ],
      "operation": "join",
      "keep_tools": false
    },
    {
      "id": 345,
      "name": "CoreEarSlotSketch",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [9.5, -5.3],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [18.5, -5.3],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [22.0, -4.3],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [25.6, -4.3],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [25.6, 12.5],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [10.12, 12.5],
            "fixed": false
          },
          {
            "id": "l6.end",
            "pos": [10.115655768129031, 8.251298071960663],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [14.499999999999995, 1.4999999999999987],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [6.494098742285395, 0.658545870695389],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [16.054130827900917, 1.7438201940150306],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 8,
            "a": 7,
            "b": 9,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 10,
            "a": 9,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "a": 2,
          "l": 6
        }
      }
    },
    {
      "id": 346,
      "name": "CoreEarSlotCut",
      "suppressed": false,
      "param_names": [
        "d121"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 345,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "10.4",
        "convention": "total_distance",
        "direction": "symmetric"
      },
      "operation": "cut",
      "targets": [
        "StealthBarEndCore"
      ]
    },
    {
      "id": 347,
      "name": "CollarFunnelInPos",
      "suppressed": false,
      "param_names": [
        "d122"
      ],
      "participants": [
        "StealthBarEndCore"
      ],
      "name_kept_by": [],
      "type": "sphere",
      "center": [0.0, 8.1, 0.0],
      "radius": "1.9",
      "operation": "cut"
    },
    {
      "id": 348,
      "name": "CollarFunnelConePos",
      "suppressed": false,
      "param_names": [
        "d123",
        "d124",
        "d125"
      ],
      "participants": [
        "StealthBarEndCore"
      ],
      "name_kept_by": [],
      "type": "cone",
      "base": [0.0, 8.1, 0.0],
      "axis": [0.28103404008430954, -0.7974341137392319, 0.5339650761602451],
      "radius": "1.88",
      "top_radius": "1.65",
      "height": "7.1166",
      "operation": "cut"
    },
    {
      "id": 349,
      "name": "CollarFunnelElbPos",
      "suppressed": false,
      "param_names": [
        "d126"
      ],
      "participants": [
        "StealthBarEndCore"
      ],
      "name_kept_by": [],
      "type": "sphere",
      "center": [2.0, 2.425, 3.8],
      "radius": "1.68",
      "operation": "cut"
    },
    {
      "id": 350,
      "name": "CollarFunnelExitPos",
      "suppressed": false,
      "param_names": [
        "d127",
        "d128"
      ],
      "participants": [
        "StealthBarEndCore"
      ],
      "name_kept_by": [],
      "type": "cylinder",
      "base": [2.0, 2.425, 3.8],
      "axis": [1.0, 0.0, 0.0],
      "radius": "(3.3 mm) / 2",
      "height": "3.7",
      "operation": "cut"
    },
    {
      "id": 351,
      "name": "CollarFunnelInNeg",
      "suppressed": false,
      "param_names": [
        "d129"
      ],
      "participants": [
        "StealthBarEndCore"
      ],
      "name_kept_by": [],
      "type": "sphere",
      "center": [0.0, -8.1, 0.0],
      "radius": "1.9",
      "operation": "cut"
    },
    {
      "id": 352,
      "name": "CollarFunnelConeNeg",
      "suppressed": false,
      "param_names": [
        "d130",
        "d131",
        "d132"
      ],
      "participants": [
        "StealthBarEndCore"
      ],
      "name_kept_by": [],
      "type": "cone",
      "base": [0.0, -8.1, 0.0],
      "axis": [0.28103404008430954, 0.7974341137392319, 0.5339650761602451],
      "radius": "1.88",
      "top_radius": "1.65",
      "height": "7.1166",
      "operation": "cut"
    },
    {
      "id": 353,
      "name": "CollarFunnelElbNeg",
      "suppressed": false,
      "param_names": [
        "d133"
      ],
      "participants": [
        "StealthBarEndCore"
      ],
      "name_kept_by": [],
      "type": "sphere",
      "center": [2.0, -2.425, 3.8],
      "radius": "1.68",
      "operation": "cut"
    },
    {
      "id": 354,
      "name": "CollarFunnelExitNeg",
      "suppressed": false,
      "param_names": [
        "d134",
        "d135"
      ],
      "participants": [
        "StealthBarEndCore"
      ],
      "name_kept_by": [],
      "type": "cylinder",
      "base": [2.0, -2.425, 3.8],
      "axis": [1.0, 0.0, 0.0],
      "radius": "(3.3 mm) / 2",
      "height": "3.7",
      "operation": "cut"
    },
    {
      "id": 355,
      "name": "CoreBungeeRearChamberSk",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [5.3, -6.35],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [7.5, -6.35],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [9.5, -5.3],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [14.0, -5.3],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [14.0, 5.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [6.494098742285399, 0.6585458706953893],
            "fixed": false
          },
          {
            "id": "l6.end",
            "pos": [5.3, -0.8],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "l7",
            "type": "line",
            "a": 7,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "l": 7
        }
      }
    },
    {
      "id": 356,
      "name": "CoreBungeeRearChamberCut",
      "suppressed": false,
      "param_names": [
        "d136"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 355,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "10.4",
        "convention": "total_distance",
        "direction": "symmetric"
      },
      "operation": "cut",
      "targets": [
        "StealthBarEndCore"
      ]
    },
    {
      "id": 357,
      "name": "CoreBungeeWindowSketch",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [5.3, -6.35],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [23.2, -6.35],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [30.2, -6.35],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [30.2, 14.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [10.12, 14.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [10.12, 8.25],
            "fixed": false
          },
          {
            "id": "l6.end",
            "pos": [6.494098742285399, 0.6585458706953893],
            "fixed": false
          },
          {
            "id": "l7.end",
            "pos": [5.3, -0.8],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "l7",
            "type": "line",
            "a": 7,
            "b": 8,
            "construction": false
          },
          {
            "id": "l8",
            "type": "line",
            "a": 8,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "l": 8
        }
      }
    },
    {
      "id": 358,
      "name": "CoreBungeeWindowCut",
      "suppressed": false,
      "param_names": [
        "d137"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 357,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "6.6",
        "convention": "total_distance",
        "direction": "symmetric"
      },
      "operation": "cut",
      "targets": [
        "StealthBarEndCore"
      ]
    },
    {
      "id": 359,
      "name": "JournalUPocketSketch",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [14.499999999999996, 1.4999999999999991],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [14.5, 5.8],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [14.5, -2.8000000000000016],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [25.0, 5.8],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [25.0, -2.8],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 5,
            "b": 3,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "a": 1,
          "l": 3
        }
      }
    },
    {
      "id": 360,
      "name": "JournalUPocketCut",
      "suppressed": false,
      "param_names": [
        "d138"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 359,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "13.3",
        "convention": "total_distance",
        "direction": "symmetric"
      },
      "operation": "cut",
      "targets": [
        "StealthBarEndCore"
      ]
    },
    {
      "id": 361,
      "name": "HingeBoltBorePos",
      "suppressed": false,
      "param_names": [
        "d139",
        "d140"
      ],
      "participants": [
        "StealthBarEndCore"
      ],
      "name_kept_by": [],
      "type": "cylinder",
      "base": [14.5, 6.2, -1.5],
      "axis": [0.0, 1.0, 0.0],
      "radius": "(2.2 mm) / 2",
      "height": "6",
      "operation": "cut"
    },
    {
      "id": 362,
      "name": "HingeBoltBoreNeg",
      "suppressed": false,
      "param_names": [
        "d141",
        "d142"
      ],
      "participants": [
        "StealthBarEndCore"
      ],
      "name_kept_by": [],
      "type": "cylinder",
      "base": [14.5, -12.2, -1.5],
      "axis": [0.0, 1.0, 0.0],
      "radius": "(2.2 mm) / 2",
      "height": "6",
      "operation": "cut"
    },
    {
      "id": 363,
      "name": "HingeBoltCSKPos",
      "suppressed": false,
      "param_names": [
        "d143",
        "d144",
        "d145"
      ],
      "participants": [
        "StealthBarEndCore"
      ],
      "name_kept_by": [],
      "type": "cone",
      "base": [14.5, 11.4, -1.5],
      "axis": [0.0, -1.0, 0.0],
      "radius": "2.6",
      "top_radius": "1.1",
      "height": "1.5",
      "operation": "cut"
    },
    {
      "id": 364,
      "name": "HingeBoltCSKNeg",
      "suppressed": false,
      "param_names": [
        "d146",
        "d147",
        "d148"
      ],
      "participants": [
        "StealthBarEndCore"
      ],
      "name_kept_by": [],
      "type": "cone",
      "base": [14.5, -11.4, -1.5],
      "axis": [0.0, 1.0, 0.0],
      "radius": "2.6",
      "top_radius": "1.1",
      "height": "1.5",
      "operation": "cut"
    },
    {
      "id": 365,
      "name": "CoreNutPosSketch",
      "suppressed": false,
      "param_names": [
        "d149"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XZ"
        },
        "distance": "6.65"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [16.780533563299024, 1.5],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [15.640266781649512, 3.4749999999999996],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [13.35973321835049, 3.475],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [12.219466436700978, 1.5000000000000002],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [13.359733218350488, -0.4749999999999994],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [15.640266781649512, -0.47499999999999987],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "l": 6
        }
      }
    },
    {
      "id": 366,
      "name": "CoreNutPosPocket",
      "suppressed": false,
      "param_names": [
        "d150",
        "d151"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 365,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "1.65",
        "convention": "total_distance",
        "direction": "positive",
        "taper": "-1.8"
      },
      "operation": "cut",
      "targets": [
        "StealthBarEndCore"
      ]
    },
    {
      "id": 367,
      "name": "CoreNutNegSketch",
      "suppressed": false,
      "param_names": [
        "d152"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XZ"
        },
        "distance": "-6.65"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [16.780533563299024, 1.5],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [15.640266781649512, 3.4749999999999996],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [13.35973321835049, 3.475],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [12.219466436700978, 1.5000000000000002],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [13.359733218350488, -0.4749999999999994],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [15.640266781649512, -0.47499999999999987],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "l": 6
        }
      }
    },
    {
      "id": 368,
      "name": "CoreNutNegPocket",
      "suppressed": false,
      "param_names": [
        "d153",
        "d154"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 367,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "1.65",
        "convention": "total_distance",
        "direction": "negative",
        "taper": "-1.8"
      },
      "operation": "cut",
      "targets": [
        "StealthBarEndCore"
      ]
    },
    {
      "id": 369,
      "name": "CoreNutPosChSk",
      "suppressed": false,
      "param_names": [
        "d155"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XZ"
        },
        "distance": "6.6"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [17.18467875173176, 1.5],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [15.84233937586588, 3.825],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [13.15766062413412, 3.8250000000000006],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [11.81532124826824, 1.5000000000000002],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [13.157660624134119, -0.8249999999999997],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [15.84233937586588, -0.8250000000000002],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "l": 6
        }
      }
    },
    {
      "id": 370,
      "name": "CoreNutPosChamfer",
      "suppressed": false,
      "param_names": [
        "d156",
        "d157"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 369,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "0.35",
        "convention": "total_distance",
        "direction": "positive",
        "taper": "-45"
      },
      "operation": "cut",
      "targets": [
        "StealthBarEndCore"
      ]
    },
    {
      "id": 371,
      "name": "CoreNutNegChSk",
      "suppressed": false,
      "param_names": [
        "d158"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XZ"
        },
        "distance": "-6.6"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [17.18467875173176, 1.5],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [15.84233937586588, 3.825],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [13.15766062413412, 3.8250000000000006],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [11.81532124826824, 1.5000000000000002],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [13.157660624134119, -0.8249999999999997],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [15.84233937586588, -0.8250000000000002],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "l": 6
        }
      }
    },
    {
      "id": 372,
      "name": "CoreNutNegChamfer",
      "suppressed": false,
      "param_names": [
        "d159",
        "d160"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 371,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "0.35",
        "convention": "total_distance",
        "direction": "negative",
        "taper": "-45"
      },
      "operation": "cut",
      "targets": [
        "StealthBarEndCore"
      ]
    },
    {
      "id": 373,
      "name": "StealthSpoolUnifiedSketch",
      "suppressed": false,
      "param_names": [
        "d161"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "17"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [39.999999999999986, 0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [47.71945593937811, 2.1],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [47.71945593937811, -2.1],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [51.0, -2.1],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [51.00000000000011, 0.0],
            "fixed": false
          },
          {
            "id": "a2.end",
            "pos": [51.0, 2.1],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l1",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 5,
            "a": 4,
            "b": 6,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 6,
            "b": 2,
            "construction": false
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 1,
            "r": 6.0,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "a": 2,
          "c": 1,
          "l": 2
        }
      }
    },
    {
      "id": 374,
      "name": "StealthSpoolUnifiedPocket",
      "suppressed": false,
      "param_names": [
        "d162"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 373,
      "profiles": {
        "type": "drawn_material_filled"
      },
      "extent": {
        "distance": "14",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut",
      "targets": [
        "StealthBarEndCore"
      ]
    },
    {
      "id": 375,
      "name": "StealthSpoolKeywayVertFillet",
      "suppressed": false,
      "param_names": [
        "d163"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 1.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227184, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 1.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227184, 30.220416934809535]
        }
      ],
      "edge_names": [
        "F374:side:a1|F374:side:l2",
        "F374:side:a1|F374:side:l1"
      ],
      "type": "fillet",
      "edges": [
        [47.719, 2.1, 14.5],
        [47.719, -2.1, 14.5]
      ],
      "radius": "1",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 376,
      "name": "StealthSpoolCeilingFillet",
      "suppressed": false,
      "param_names": [
        "d164"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        }
      ],
      "edge_names": [
        "F374:side:a1|F374:start",
        "F374:side:c1|F374:start"
      ],
      "type": "fillet",
      "edges": [
        [40.0, 8.0, 17.0],
        [40.0, 6.0, 17.0]
      ],
      "radius": "0.75",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 377,
      "name": "StealthLeaderTopBore",
      "suppressed": false,
      "param_names": [
        "d165",
        "d166"
      ],
      "participants": [
        "StealthBarEndCore"
      ],
      "name_kept_by": [],
      "type": "cylinder",
      "base": [33.0, 0.0, 6.0],
      "axis": [0.0, 0.0, 1.0],
      "radius": "(4.2 mm) / 2",
      "height": "26",
      "operation": "cut"
    },
    {
      "id": 378,
      "name": "LeverOuterShellSketch",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [19.415484444854517, -38.99681481428907],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [55.5, -8.2],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [21.63585081935942, 8.391011034953266],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [55.5, -14.25],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [22.912637113871746, -3.7567991011933923],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [14.500000000000002, 1.4999999999999944],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 6,
            "a": 5,
            "b": 3,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "a": 2,
          "l": 2
        }
      }
    },
    {
      "id": 379,
      "name": "LeverOuterShell",
      "suppressed": false,
      "body_names": [
        "StealthBarEndLever"
      ],
      "requested_body_names": [
        "StealthBarEndLever"
      ],
      "param_names": [
        "d167"
      ],
      "type": "extrude",
      "sketch": 378,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "24.2",
        "convention": "total_distance",
        "direction": "symmetric"
      },
      "operation": "new_body"
    },
    {
      "id": 380,
      "name": "LeverStadiumSketch",
      "suppressed": false,
      "param_names": [
        "d168"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "-15"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [18.0, 11.083801936224853],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [46.02102767516183, 9.891043205686032],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [45.60000000000001, -0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [46.02102767516183, -9.891043205686032],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [18.0, -11.083801936224853],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 3,
            "a": 4,
            "b": 2,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 5,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "a": 1,
          "l": 3
        }
      }
    },
    {
      "id": 381,
      "name": "LeverStadium",
      "suppressed": false,
      "param_names": [
        "d169"
      ],
      "type": "extrude",
      "sketch": 380,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "35",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "intersect",
      "targets": [
        "StealthBarEndLever"
      ]
    },
    {
      "id": 382,
      "name": "LeverHullSculpt",
      "suppressed": false,
      "param_names": [
        "d170"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [21.63585081935941, -10.929036277448828, -8.391011034953264],
          "max": [55.50000000000003, 10.92903627744883, 14.250000000000005]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [21.63585081935941, -10.929036277448828, -8.391011034953264],
          "max": [55.50000000000003, 10.92903627744883, 14.250000000000005]
        }
      ],
      "edge_names": [
        "F379:side:a1|F381:side:l1",
        "F379:side:a1|F381:side:l2"
      ],
      "type": "fillet",
      "edges": [
        [40.5, 10.126, -3.5],
        [40.5, -10.126, -3.5]
      ],
      "radius": "6",
      "body": "StealthBarEndLever",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 383,
      "name": "LeverTrimFront",
      "suppressed": false,
      "param_names": [
        "d171",
        "d172",
        "d173"
      ],
      "participants": [
        "StealthBarEndLever"
      ],
      "name_kept_by": [],
      "type": "box",
      "corner": [44.0, -15.0, -15.0],
      "length": "15",
      "width": "30",
      "height": "35",
      "operation": "cut"
    },
    {
      "id": 384,
      "name": "LeverTopEdgeBreak",
      "suppressed": false,
      "param_names": [
        "d174"
      ],
      "edge_refs": [
        {
          "dir": [-0.9510889974350577, 0.04048458601736593, -0.3062527016256011],
          "min": [21.635850819359405, -10.874687878187164, -8.391011034953273],
          "max": [44.000000000000014, 10.874687878187162, 10.546975279713624]
        },
        {
          "dir": [0.9510889974350577, 0.04048458601736593, 0.3062527016256011],
          "min": [21.635850819359405, -10.874687878187164, -8.391011034953273],
          "max": [44.000000000000014, 10.874687878187162, 10.546975279713624]
        },
        {
          "dir": [0.0, 1.0, 0.0],
          "min": [21.635850819359405, -10.874687878187164, -8.391011034953273],
          "max": [44.000000000000014, 10.874687878187162, 10.546975279713624]
        },
        {
          "dir": [0.0, 1.0, 0.0],
          "min": [21.635850819359405, -10.874687878187164, -8.391011034953273],
          "max": [44.000000000000014, 10.874687878187162, 10.546975279713624]
        }
      ],
      "edge_names": [
        "F379:side:l2|F381:side:l1",
        "F379:side:l2|F381:side:l2",
        "F379:side:a2|F379:side:l2",
        "F379:side:a2|F379:side:l2"
      ],
      "type": "fillet",
      "edges": [
        [33.456, 10.426, 7.152],
        [33.456, -10.426, 7.152],
        [22.913, 6.764, 3.757],
        [22.913, -6.764, 3.757]
      ],
      "radius": "1",
      "body": "StealthBarEndLever",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 385,
      "name": "LeverRearCheekBreak",
      "suppressed": false,
      "param_names": [
        "d175"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [21.635850819359405, -10.853143505968106, -8.391011034953273],
          "max": [44.000000000000014, 10.853143505968097, 10.546975279713614]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [21.635850819359405, -10.853143505968106, -8.391011034953273],
          "max": [44.000000000000014, 10.853143505968097, 10.546975279713614]
        }
      ],
      "edge_names": [
        "F379:side:a2|F381:side:l1",
        "F379:side:a2|F381:side:l2"
      ],
      "type": "fillet",
      "edges": [
        [24.21, 10.82, 0.34],
        [24.21, -10.82, 0.34]
      ],
      "radius": "0.5",
      "body": "StealthBarEndLever",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 386,
      "name": "LeverEarSketch",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [15.695194149836995, 2.488077659934801],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [11.914256823682614, 7.769384517329279],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [11.0, -1.9999999999999996],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [15.348818897637793, 0.8047244094488122],
            "fixed": false
          },
          {
            "id": "a2.end",
            "pos": [18.5, -3.299999999999999],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [24.2, -2.4],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [27.5, -2.4],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [27.5, 6.6],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [23.2, 7.85],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [21.63, 7.8],
            "fixed": false
          },
          {
            "id": "l6.end",
            "pos": [18.97, 7.6],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 4,
            "a": 3,
            "b": 5,
            "construction": false
          },
          {
            "id": "l1",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 7,
            "b": 8,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 8,
            "b": 9,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 9,
            "b": 10,
            "construction": false
          },
          {
            "id": "l6",
            "type": "line",
            "a": 10,
            "b": 11,
            "construction": false
          },
          {
            "id": "l7",
            "type": "line",
            "a": 11,
            "b": 2,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "a": 2,
          "l": 7
        }
      }
    },
    {
      "id": 387,
      "name": "LeverEarsJoin",
      "suppressed": false,
      "param_names": [
        "d176"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 386,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "9.9",
        "convention": "total_distance",
        "direction": "symmetric"
      },
      "operation": "join",
      "targets": [
        "StealthBarEndLever"
      ]
    },
    {
      "id": 388,
      "name": "LeverJournals",
      "suppressed": false,
      "param_names": [
        "d177",
        "d178"
      ],
      "participants": [
        "StealthBarEndLever"
      ],
      "name_kept_by": [],
      "type": "cylinder",
      "base": [14.5, -6.5, -1.5],
      "axis": [0.0, 1.0, 0.0],
      "radius": "(8 mm) / 2",
      "height": "13",
      "operation": "join"
    },
    {
      "id": 389,
      "name": "LeverPivotBore",
      "suppressed": false,
      "param_names": [
        "d179",
        "d180"
      ],
      "participants": [
        "StealthBarEndLever"
      ],
      "name_kept_by": [],
      "type": "cylinder",
      "base": [14.5, -7.5, -1.5],
      "axis": [0.0, 1.0, 0.0],
      "radius": "(2.6 mm) / 2",
      "height": "15",
      "operation": "cut"
    },
    {
      "id": 390,
      "name": "LeverBungeeSlotSketch",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [8.0, -14.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [39.2, -14.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [39.2, -1.8],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [25.5, 4.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [23.5, 4.55],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [21.2, 9.5],
            "fixed": false
          },
          {
            "id": "l6.end",
            "pos": [8.0, 9.5],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "l7",
            "type": "line",
            "a": 7,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "l": 7
        }
      }
    },
    {
      "id": 391,
      "name": "LeverBungeeSlotCut",
      "suppressed": false,
      "param_names": [
        "d181"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 390,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "6.6",
        "convention": "total_distance",
        "direction": "symmetric"
      },
      "operation": "cut",
      "targets": [
        "StealthBarEndLever"
      ]
    },
    {
      "id": 392,
      "name": "LeverShutterApronSketch",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "a1.center",
            "pos": [14.499999999999998, 1.4999999999999927],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [18.967167917422795, 7.6485291572496],
            "fixed": false
          },
          {
            "id": "a1.end",
            "pos": [12.532975257220842, 8.841036279796917],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [21.63, 7.8],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [23.2, 7.9],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [25.5, 7.3],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [25.5, 4.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [23.5, 4.55],
            "fixed": false
          },
          {
            "id": "l6.end",
            "pos": [17.938543725910968, 6.2327494170934425],
            "fixed": false
          },
          {
            "id": "a2.end",
            "pos": [12.98590858615025, 7.150666083791055],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [12.759441921685532, 7.995851181793982],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l1",
            "type": "line",
            "a": 2,
            "b": 4,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 7,
            "b": 8,
            "construction": false
          },
          {
            "id": "l6",
            "type": "line",
            "a": 8,
            "b": 9,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 1,
            "a": 9,
            "b": 10,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 11,
            "a": 3,
            "b": 10,
            "construction": false,
            "reversed": true
          }
        ],
        "constraints": [],
        "counters": {
          "a": 3,
          "l": 6
        }
      }
    },
    {
      "id": 393,
      "name": "LeverShutterApronJoin",
      "suppressed": false,
      "param_names": [
        "d182"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 392,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "9.9",
        "convention": "total_distance",
        "direction": "symmetric"
      },
      "operation": "join",
      "targets": [
        "StealthBarEndLever"
      ]
    },
    {
      "id": 394,
      "name": "KnobOuterShell",
      "suppressed": false,
      "body_names": [
        "StealthBarEndKnob"
      ],
      "requested_body_names": [
        "StealthBarEndKnob"
      ],
      "param_names": [
        "d183"
      ],
      "type": "extrude",
      "sketch": 378,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "24.2",
        "convention": "total_distance",
        "direction": "symmetric"
      },
      "operation": "new_body"
    },
    {
      "id": 395,
      "name": "KnobStadiumSketch",
      "suppressed": false,
      "param_names": [
        "d184"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "-15"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [18.0, 11.083801936224853],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [46.02102767516183, 9.891043205686032],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [45.60000000000001, -0.0],
            "fixed": false
          },
          {
            "id": "a1.start",
            "pos": [46.02102767516183, -9.891043205686032],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [18.0, -11.083801936224853],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 3,
            "a": 4,
            "b": 2,
            "construction": false,
            "reversed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 5,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "a": 1,
          "l": 3
        }
      }
    },
    {
      "id": 396,
      "name": "KnobStadium",
      "suppressed": false,
      "param_names": [
        "d185"
      ],
      "type": "extrude",
      "sketch": 395,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "35",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "intersect",
      "targets": [
        "StealthBarEndKnob"
      ]
    },
    {
      "id": 397,
      "name": "KnobHullSculpt",
      "suppressed": false,
      "param_names": [
        "d186"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [21.63585081935941, -10.929036277448828, -8.391011034953264],
          "max": [55.50000000000003, 10.92903627744883, 14.250000000000005]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [21.63585081935941, -10.929036277448828, -8.391011034953264],
          "max": [55.50000000000003, 10.92903627744883, 14.250000000000005]
        }
      ],
      "edge_names": [
        "F394:side:a1|F396:side:l1",
        "F394:side:a1|F396:side:l2"
      ],
      "type": "fillet",
      "edges": [
        [40.5, 10.126, -3.5],
        [40.5, -10.126, -3.5]
      ],
      "radius": "6",
      "body": "StealthBarEndKnob",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 398,
      "name": "KnobKeepFront",
      "suppressed": false,
      "param_names": [
        "d187",
        "d188",
        "d189"
      ],
      "participants": [
        "StealthBarEndKnob"
      ],
      "type": "box",
      "corner": [44.4, -15.0, -15.0],
      "length": "15",
      "width": "30",
      "height": "35",
      "operation": "intersect"
    },
    {
      "id": 399,
      "name": "ClawSocketSketch",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [44.2, 0.0, 4.65],
          "x_dir": [0.0, 1.0, 0.0],
          "y_dir": [0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p5",
            "pos": [-2.0999999999999996, -3.45],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [-5.5, -0.04999999999999982],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [-2.1, -0.050000000000000266],
            "fixed": false
          },
          {
            "id": "p7",
            "pos": [2.0999999999999996, -3.45],
            "fixed": false
          },
          {
            "id": "p8",
            "pos": [5.5, -0.04999999999999982],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [2.1, -0.050000000000000266],
            "fixed": false
          },
          {
            "id": "p9",
            "pos": [5.5, 0.04999999999999982],
            "fixed": false
          },
          {
            "id": "p10",
            "pos": [2.0999999999999996, 3.45],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [2.1, 0.050000000000000266],
            "fixed": false
          },
          {
            "id": "p11",
            "pos": [-2.0999999999999996, 3.45],
            "fixed": false
          },
          {
            "id": "p12",
            "pos": [-5.5, 0.04999999999999982],
            "fixed": false
          },
          {
            "id": "a4.center",
            "pos": [-2.1, 0.050000000000000266],
            "fixed": false
          },
          {
            "id": "p13",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 4,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 5,
            "b": 7,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 8,
            "b": 10,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 11,
            "b": 2,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 3,
            "a": 2,
            "b": 1,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 6,
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 9,
            "a": 7,
            "b": 8,
            "construction": false
          },
          {
            "id": "a4",
            "type": "arc",
            "c": 12,
            "a": 10,
            "b": 11,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 3,
            "b": 9,
            "construction": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "horizontal",
            "l": 0
          },
          {
            "id": "k2",
            "type": "horizontal",
            "l": 2
          },
          {
            "id": "k3",
            "type": "vertical",
            "l": 1
          },
          {
            "id": "k4",
            "type": "vertical",
            "l": 3
          },
          {
            "id": "k5",
            "type": "tangent",
            "a": 0,
            "b": 4
          },
          {
            "id": "k6",
            "type": "tangent",
            "a": 3,
            "b": 4
          },
          {
            "id": "k7",
            "type": "radius",
            "c": 4,
            "value": 3.4,
            "param": "d190"
          },
          {
            "id": "k8",
            "type": "tangent",
            "a": 0,
            "b": 5
          },
          {
            "id": "k9",
            "type": "tangent",
            "a": 1,
            "b": 5
          },
          {
            "id": "k10",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k11",
            "type": "tangent",
            "a": 1,
            "b": 6
          },
          {
            "id": "k12",
            "type": "tangent",
            "a": 2,
            "b": 6
          },
          {
            "id": "k13",
            "type": "equal",
            "a": 4,
            "b": 6
          },
          {
            "id": "k14",
            "type": "tangent",
            "a": 2,
            "b": 7
          },
          {
            "id": "k15",
            "type": "tangent",
            "a": 3,
            "b": 7
          },
          {
            "id": "k16",
            "type": "equal",
            "a": 4,
            "b": 7
          },
          {
            "id": "k17",
            "type": "midpoint",
            "p": 13,
            "l": 8
          }
        ],
        "counters": {
          "a": 4,
          "k": 17,
          "l": 5,
          "p": 13
        }
      }
    },
    {
      "id": 400,
      "name": "ClawSocketCut",
      "suppressed": false,
      "param_names": [
        "d191"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 399,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "2.2",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut",
      "targets": [
        "StealthBarEndLever"
      ]
    },
    {
      "id": 401,
      "name": "ClawTwinBoreSketch",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [38.5, 0.0, 4.65],
          "x_dir": [0.0, 1.0, 0.0],
          "y_dir": [0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p5",
            "pos": [-1.5999999999999996, -1.75],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [-3.3, -0.04999999999999982],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [-1.5999999999999999, -0.050000000000000044],
            "fixed": false
          },
          {
            "id": "p7",
            "pos": [1.5999999999999996, -1.75],
            "fixed": false
          },
          {
            "id": "p8",
            "pos": [3.3, -0.04999999999999982],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [1.5999999999999999, -0.050000000000000044],
            "fixed": false
          },
          {
            "id": "p9",
            "pos": [3.3, 0.04999999999999982],
            "fixed": false
          },
          {
            "id": "p10",
            "pos": [1.5999999999999996, 1.75],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [1.5999999999999999, 0.050000000000000044],
            "fixed": false
          },
          {
            "id": "p11",
            "pos": [-1.5999999999999996, 1.75],
            "fixed": false
          },
          {
            "id": "p12",
            "pos": [-3.3, 0.04999999999999982],
            "fixed": false
          },
          {
            "id": "a4.center",
            "pos": [-1.5999999999999999, 0.050000000000000044],
            "fixed": false
          },
          {
            "id": "p13",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 4,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 5,
            "b": 7,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 8,
            "b": 10,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 11,
            "b": 2,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 3,
            "a": 2,
            "b": 1,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 6,
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 9,
            "a": 7,
            "b": 8,
            "construction": false
          },
          {
            "id": "a4",
            "type": "arc",
            "c": 12,
            "a": 10,
            "b": 11,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 3,
            "b": 9,
            "construction": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "horizontal",
            "l": 0
          },
          {
            "id": "k2",
            "type": "horizontal",
            "l": 2
          },
          {
            "id": "k3",
            "type": "vertical",
            "l": 1
          },
          {
            "id": "k4",
            "type": "vertical",
            "l": 3
          },
          {
            "id": "k5",
            "type": "tangent",
            "a": 0,
            "b": 4
          },
          {
            "id": "k6",
            "type": "tangent",
            "a": 3,
            "b": 4
          },
          {
            "id": "k7",
            "type": "radius",
            "c": 4,
            "value": 1.7,
            "param": "d192"
          },
          {
            "id": "k8",
            "type": "tangent",
            "a": 0,
            "b": 5
          },
          {
            "id": "k9",
            "type": "tangent",
            "a": 1,
            "b": 5
          },
          {
            "id": "k10",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k11",
            "type": "tangent",
            "a": 1,
            "b": 6
          },
          {
            "id": "k12",
            "type": "tangent",
            "a": 2,
            "b": 6
          },
          {
            "id": "k13",
            "type": "equal",
            "a": 4,
            "b": 6
          },
          {
            "id": "k14",
            "type": "tangent",
            "a": 2,
            "b": 7
          },
          {
            "id": "k15",
            "type": "tangent",
            "a": 3,
            "b": 7
          },
          {
            "id": "k16",
            "type": "equal",
            "a": 4,
            "b": 7
          },
          {
            "id": "k17",
            "type": "midpoint",
            "p": 13,
            "l": 8
          }
        ],
        "counters": {
          "a": 4,
          "k": 17,
          "l": 5,
          "p": 13
        }
      }
    },
    {
      "id": 402,
      "name": "ClawTwinBoreCut",
      "suppressed": false,
      "param_names": [
        "d193"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 401,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "4",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "cut",
      "targets": [
        "StealthBarEndLever"
      ]
    },
    {
      "id": 403,
      "name": "KnobSpigotSketch",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [44.8, 0.0, 4.65],
          "x_dir": [0.0, 1.0, 0.0],
          "y_dir": [0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p5",
            "pos": [-2.0999999999999996, -3.15],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [-5.2, -0.04999999999999938],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [-2.1, -0.04999999999999982],
            "fixed": false
          },
          {
            "id": "p7",
            "pos": [2.0999999999999996, -3.15],
            "fixed": false
          },
          {
            "id": "p8",
            "pos": [5.2, -0.04999999999999938],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [2.1, -0.04999999999999982],
            "fixed": false
          },
          {
            "id": "p9",
            "pos": [5.2, 0.04999999999999938],
            "fixed": false
          },
          {
            "id": "p10",
            "pos": [2.0999999999999996, 3.15],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [2.1, 0.04999999999999982],
            "fixed": false
          },
          {
            "id": "p11",
            "pos": [-2.0999999999999996, 3.15],
            "fixed": false
          },
          {
            "id": "p12",
            "pos": [-5.2, 0.04999999999999938],
            "fixed": false
          },
          {
            "id": "a4.center",
            "pos": [-2.1, 0.04999999999999982],
            "fixed": false
          },
          {
            "id": "p13",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 4,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 5,
            "b": 7,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 8,
            "b": 10,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 11,
            "b": 2,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 3,
            "a": 2,
            "b": 1,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 6,
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 9,
            "a": 7,
            "b": 8,
            "construction": false
          },
          {
            "id": "a4",
            "type": "arc",
            "c": 12,
            "a": 10,
            "b": 11,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 3,
            "b": 9,
            "construction": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "horizontal",
            "l": 0
          },
          {
            "id": "k2",
            "type": "horizontal",
            "l": 2
          },
          {
            "id": "k3",
            "type": "vertical",
            "l": 1
          },
          {
            "id": "k4",
            "type": "vertical",
            "l": 3
          },
          {
            "id": "k5",
            "type": "tangent",
            "a": 0,
            "b": 4
          },
          {
            "id": "k6",
            "type": "tangent",
            "a": 3,
            "b": 4
          },
          {
            "id": "k7",
            "type": "radius",
            "c": 4,
            "value": 3.1,
            "param": "d194"
          },
          {
            "id": "k8",
            "type": "tangent",
            "a": 0,
            "b": 5
          },
          {
            "id": "k9",
            "type": "tangent",
            "a": 1,
            "b": 5
          },
          {
            "id": "k10",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k11",
            "type": "tangent",
            "a": 1,
            "b": 6
          },
          {
            "id": "k12",
            "type": "tangent",
            "a": 2,
            "b": 6
          },
          {
            "id": "k13",
            "type": "equal",
            "a": 4,
            "b": 6
          },
          {
            "id": "k14",
            "type": "tangent",
            "a": 2,
            "b": 7
          },
          {
            "id": "k15",
            "type": "tangent",
            "a": 3,
            "b": 7
          },
          {
            "id": "k16",
            "type": "equal",
            "a": 4,
            "b": 7
          },
          {
            "id": "k17",
            "type": "midpoint",
            "p": 13,
            "l": 8
          }
        ],
        "counters": {
          "a": 4,
          "k": 17,
          "l": 5,
          "p": 13
        }
      }
    },
    {
      "id": 404,
      "name": "KnobSpigotJoin",
      "suppressed": false,
      "param_names": [
        "d195"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 403,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "2.6",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "join",
      "targets": [
        "StealthBarEndKnob"
      ]
    },
    {
      "id": 405,
      "name": "KnobSpigotMouthSk0",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [41.8, 0.0, 4.65],
          "x_dir": [0.0, 1.0, 0.0],
          "y_dir": [0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p5",
            "pos": [-1.7999999999999996, -1.55],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [-3.3, -0.04999999999999982],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [-1.7999999999999998, -0.050000000000000044],
            "fixed": false
          },
          {
            "id": "p7",
            "pos": [1.7999999999999996, -1.55],
            "fixed": false
          },
          {
            "id": "p8",
            "pos": [3.3, -0.04999999999999982],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [1.7999999999999998, -0.050000000000000044],
            "fixed": false
          },
          {
            "id": "p9",
            "pos": [3.3, 0.04999999999999982],
            "fixed": false
          },
          {
            "id": "p10",
            "pos": [1.7999999999999996, 1.55],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [1.7999999999999998, 0.050000000000000044],
            "fixed": false
          },
          {
            "id": "p11",
            "pos": [-1.7999999999999996, 1.55],
            "fixed": false
          },
          {
            "id": "p12",
            "pos": [-3.3, 0.04999999999999982],
            "fixed": false
          },
          {
            "id": "a4.center",
            "pos": [-1.7999999999999998, 0.050000000000000044],
            "fixed": false
          },
          {
            "id": "p13",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 4,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 5,
            "b": 7,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 8,
            "b": 10,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 11,
            "b": 2,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 3,
            "a": 2,
            "b": 1,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 6,
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 9,
            "a": 7,
            "b": 8,
            "construction": false
          },
          {
            "id": "a4",
            "type": "arc",
            "c": 12,
            "a": 10,
            "b": 11,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 3,
            "b": 9,
            "construction": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "horizontal",
            "l": 0
          },
          {
            "id": "k2",
            "type": "horizontal",
            "l": 2
          },
          {
            "id": "k3",
            "type": "vertical",
            "l": 1
          },
          {
            "id": "k4",
            "type": "vertical",
            "l": 3
          },
          {
            "id": "k5",
            "type": "tangent",
            "a": 0,
            "b": 4
          },
          {
            "id": "k6",
            "type": "tangent",
            "a": 3,
            "b": 4
          },
          {
            "id": "k7",
            "type": "radius",
            "c": 4,
            "value": 1.5,
            "param": "d196"
          },
          {
            "id": "k8",
            "type": "tangent",
            "a": 0,
            "b": 5
          },
          {
            "id": "k9",
            "type": "tangent",
            "a": 1,
            "b": 5
          },
          {
            "id": "k10",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k11",
            "type": "tangent",
            "a": 1,
            "b": 6
          },
          {
            "id": "k12",
            "type": "tangent",
            "a": 2,
            "b": 6
          },
          {
            "id": "k13",
            "type": "equal",
            "a": 4,
            "b": 6
          },
          {
            "id": "k14",
            "type": "tangent",
            "a": 2,
            "b": 7
          },
          {
            "id": "k15",
            "type": "tangent",
            "a": 3,
            "b": 7
          },
          {
            "id": "k16",
            "type": "equal",
            "a": 4,
            "b": 7
          },
          {
            "id": "k17",
            "type": "midpoint",
            "p": 13,
            "l": 8
          }
        ],
        "counters": {
          "a": 4,
          "k": 17,
          "l": 5,
          "p": 13
        }
      }
    },
    {
      "id": 406,
      "name": "KnobSpigotMouthExt",
      "suppressed": false,
      "param_names": [
        "d197"
      ],
      "name_kept_by": [],
      "type": "extrude",
      "sketch": 405,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "2.75",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "cut",
      "targets": [
        "StealthBarEndKnob"
      ]
    },
    {
      "id": 407,
      "name": "KnobFlareSk0",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [44.5, 0.0, 4.65],
          "x_dir": [0.0, 1.0, 0.0],
          "y_dir": [0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p5",
            "pos": [-1.7999999999999996, -1.55],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [-3.3, -0.04999999999999982],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [-1.7999999999999998, -0.050000000000000044],
            "fixed": false
          },
          {
            "id": "p7",
            "pos": [1.7999999999999996, -1.55],
            "fixed": false
          },
          {
            "id": "p8",
            "pos": [3.3, -0.04999999999999982],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [1.7999999999999998, -0.050000000000000044],
            "fixed": false
          },
          {
            "id": "p9",
            "pos": [3.3, 0.04999999999999982],
            "fixed": false
          },
          {
            "id": "p10",
            "pos": [1.7999999999999996, 1.55],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [1.7999999999999998, 0.050000000000000044],
            "fixed": false
          },
          {
            "id": "p11",
            "pos": [-1.7999999999999996, 1.55],
            "fixed": false
          },
          {
            "id": "p12",
            "pos": [-3.3, 0.04999999999999982],
            "fixed": false
          },
          {
            "id": "a4.center",
            "pos": [-1.7999999999999998, 0.050000000000000044],
            "fixed": false
          },
          {
            "id": "p13",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 4,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 5,
            "b": 7,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 8,
            "b": 10,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 11,
            "b": 2,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 3,
            "a": 2,
            "b": 1,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 6,
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 9,
            "a": 7,
            "b": 8,
            "construction": false
          },
          {
            "id": "a4",
            "type": "arc",
            "c": 12,
            "a": 10,
            "b": 11,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 3,
            "b": 9,
            "construction": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "horizontal",
            "l": 0
          },
          {
            "id": "k2",
            "type": "horizontal",
            "l": 2
          },
          {
            "id": "k3",
            "type": "vertical",
            "l": 1
          },
          {
            "id": "k4",
            "type": "vertical",
            "l": 3
          },
          {
            "id": "k5",
            "type": "tangent",
            "a": 0,
            "b": 4
          },
          {
            "id": "k6",
            "type": "tangent",
            "a": 3,
            "b": 4
          },
          {
            "id": "k7",
            "type": "radius",
            "c": 4,
            "value": 1.5,
            "param": "d198"
          },
          {
            "id": "k8",
            "type": "tangent",
            "a": 0,
            "b": 5
          },
          {
            "id": "k9",
            "type": "tangent",
            "a": 1,
            "b": 5
          },
          {
            "id": "k10",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k11",
            "type": "tangent",
            "a": 1,
            "b": 6
          },
          {
            "id": "k12",
            "type": "tangent",
            "a": 2,
            "b": 6
          },
          {
            "id": "k13",
            "type": "equal",
            "a": 4,
            "b": 6
          },
          {
            "id": "k14",
            "type": "tangent",
            "a": 2,
            "b": 7
          },
          {
            "id": "k15",
            "type": "tangent",
            "a": 3,
            "b": 7
          },
          {
            "id": "k16",
            "type": "equal",
            "a": 4,
            "b": 7
          },
          {
            "id": "k17",
            "type": "midpoint",
            "p": 13,
            "l": 8
          }
        ],
        "counters": {
          "a": 4,
          "k": 17,
          "l": 5,
          "p": 13
        }
      }
    },
    {
      "id": 408,
      "name": "KnobFlareSk1",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [45.75, 0.0, 4.65],
          "x_dir": [0.0, 1.0, 0.0],
          "y_dir": [0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p5",
            "pos": [-2.579999999999999, -1.55],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [-4.1, -0.029999999999999805],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [-2.579999999999999, -0.029999999999999805],
            "fixed": false
          },
          {
            "id": "p7",
            "pos": [2.579999999999999, -1.55],
            "fixed": false
          },
          {
            "id": "p8",
            "pos": [4.1, -0.029999999999999805],
            "fixed": false
          },
          {
            "id": "a2.center",
            "pos": [2.579999999999999, -0.029999999999999805],
            "fixed": false
          },
          {
            "id": "p9",
            "pos": [4.1, 0.029999999999999805],
            "fixed": false
          },
          {
            "id": "p10",
            "pos": [2.579999999999999, 1.55],
            "fixed": false
          },
          {
            "id": "a3.center",
            "pos": [2.579999999999999, 0.029999999999999805],
            "fixed": false
          },
          {
            "id": "p11",
            "pos": [-2.579999999999999, 1.55],
            "fixed": false
          },
          {
            "id": "p12",
            "pos": [-4.1, 0.029999999999999805],
            "fixed": false
          },
          {
            "id": "a4.center",
            "pos": [-2.579999999999999, 0.029999999999999805],
            "fixed": false
          },
          {
            "id": "p13",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 4,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 5,
            "b": 7,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 8,
            "b": 10,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 11,
            "b": 2,
            "construction": false
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 3,
            "a": 2,
            "b": 1,
            "construction": false
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 6,
            "a": 4,
            "b": 5,
            "construction": false
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 9,
            "a": 7,
            "b": 8,
            "construction": false
          },
          {
            "id": "a4",
            "type": "arc",
            "c": 12,
            "a": 10,
            "b": 11,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 3,
            "b": 9,
            "construction": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "horizontal",
            "l": 0
          },
          {
            "id": "k2",
            "type": "horizontal",
            "l": 2
          },
          {
            "id": "k3",
            "type": "vertical",
            "l": 1
          },
          {
            "id": "k4",
            "type": "vertical",
            "l": 3
          },
          {
            "id": "k5",
            "type": "tangent",
            "a": 0,
            "b": 4
          },
          {
            "id": "k6",
            "type": "tangent",
            "a": 3,
            "b": 4
          },
          {
            "id": "k7",
            "type": "radius",
            "c": 4,
            "value": 1.52,
            "param": "d199"
          },
          {
            "id": "k8",
            "type": "tangent",
            "a": 0,
            "b": 5
          },
          {
            "id": "k9",
            "type": "tangent",
            "a": 1,
            "b": 5
          },
          {
            "id": "k10",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k11",
            "type": "tangent",
            "a": 1,
            "b": 6
          },
          {
            "id": "k12",
            "type": "tangent",
            "a": 2,
            "b": 6
          },
          {
            "id": "k13",
            "type": "equal",
            "a": 4,
            "b": 6
          },
          {
            "id": "k14",
            "type": "tangent",
            "a": 2,
            "b": 7
          },
          {
            "id": "k15",
            "type": "tangent",
            "a": 3,
            "b": 7
          },
          {
            "id": "k16",
            "type": "equal",
            "a": 4,
            "b": 7
          },
          {
            "id": "k17",
            "type": "midpoint",
            "p": 13,
            "l": 8
          }
        ],
        "counters": {
          "a": 4,
          "k": 17,
          "l": 5,
          "p": 13
        }
      }
    },
    {
      "id": 409,
      "name": "KnobSpigotFlareCut",
      "suppressed": false,
      "name_kept_by": [],
      "type": "loft",
      "sections": [
        {
          "sketch": 407,
          "profiles": {
            "type": "all"
          }
        },
        {
          "sketch": 408,
          "profiles": {
            "type": "all"
          }
        }
      ],
      "operation": "cut",
      "targets": [
        "StealthBarEndKnob"
      ],
      "measured_spacing": true
    },
    {
      "id": 410,
      "name": "KnobElbPos",
      "suppressed": false,
      "param_names": [
        "d200"
      ],
      "participants": [
        "StealthBarEndKnob"
      ],
      "name_kept_by": [],
      "type": "sphere",
      "center": [45.75, 2.55, 4.65],
      "radius": "1.57",
      "operation": "cut"
    },
    {
      "id": 411,
      "name": "KnobElbNeg",
      "suppressed": false,
      "param_names": [
        "d201"
      ],
      "participants": [
        "StealthBarEndKnob"
      ],
      "name_kept_by": [],
      "type": "sphere",
      "center": [45.75, -2.55, 4.65],
      "radius": "1.57",
      "operation": "cut"
    },
    {
      "id": 412,
      "name": "KnobLegPos",
      "suppressed": false,
      "param_names": [
        "d202",
        "d203"
      ],
      "participants": [
        "StealthBarEndKnob"
      ],
      "name_kept_by": [],
      "type": "cylinder",
      "base": [45.75, 2.55, 4.65],
      "axis": [0.7431447078750747, 0.0, 0.6691307369694429],
      "radius": "(3.1 mm) / 2",
      "height": "2.8499999999999996",
      "operation": "cut"
    },
    {
      "id": 413,
      "name": "KnobLegNeg",
      "suppressed": false,
      "param_names": [
        "d204",
        "d205"
      ],
      "participants": [
        "StealthBarEndKnob"
      ],
      "name_kept_by": [],
      "type": "cylinder",
      "base": [45.75, -2.55, 4.65],
      "axis": [0.7431447078750747, 0.0, 0.6691307369694429],
      "radius": "(3.1 mm) / 2",
      "height": "2.8499999999999996",
      "operation": "cut"
    },
    {
      "id": 414,
      "name": "KnobJncPos",
      "suppressed": false,
      "param_names": [
        "d206"
      ],
      "participants": [
        "StealthBarEndKnob"
      ],
      "name_kept_by": [],
      "type": "sphere",
      "center": [47.868, 2.55, 6.557],
      "radius": "1.57",
      "operation": "cut"
    },
    {
      "id": 415,
      "name": "KnobJncNeg",
      "suppressed": false,
      "param_names": [
        "d207"
      ],
      "participants": [
        "StealthBarEndKnob"
      ],
      "name_kept_by": [],
      "type": "sphere",
      "center": [47.868, -2.55, 6.557],
      "radius": "1.57",
      "operation": "cut"
    },
    {
      "id": 416,
      "name": "KnobTorusSk",
      "suppressed": false,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [47.868, 0.0, 6.557],
          "x_dir": [0.0, 1.0, 0.0],
          "y_dir": [-0.6691307369694429, 0.0, 0.7431447078750747]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "c1.center",
            "pos": [2.55, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "c1",
            "type": "circle",
            "c": 1,
            "r": 1.55,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "c": 1
        }
      }
    },
    {
      "id": 417,
      "name": "KnobUTurnTorusCut",
      "suppressed": false,
      "param_names": [
        "d208"
      ],
      "name_kept_by": [],
      "type": "revolve",
      "sketch": 416,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "line",
        "origin": [47.868, 0.0, 6.557],
        "dir": [-0.669131, 0.0, 0.743145]
      },
      "angle": "180",
      "operation": "cut",
      "targets": [
        "StealthBarEndKnob"
      ],
      "convention": "sketch_normal",
      "join_profile_arcs": true,
      "join_profile_curves": true
    },
    {
      "id": 418,
      "name": "StealthHornTunnelTopFillet",
      "suppressed": false,
      "param_names": [
        "d209"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        }
      ],
      "edge_names": [
        "F337:side:l2|F377:side"
      ],
      "type": "fillet",
      "edges": [
        [31.282, -1.208, 30.193]
      ],
      "radius": "1.2",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 419,
      "name": "StealthSpoolPipeFullLoopFillet",
      "suppressed": false,
      "param_names": [
        "d210"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 2.220446049250313e-16, 1.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        }
      ],
      "edge_names": [
        "F374:side:c1#2|F377:side"
      ],
      "type": "fillet",
      "edges": [
        [34.244, 1.692, 12.4]
      ],
      "radius": "0.7",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 420,
      "name": "StealthSpoolPipeFullLoopFilletNeg",
      "suppressed": false,
      "param_names": [
        "d211"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 2.220446049250313e-16, 1.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        }
      ],
      "edge_names": [
        "F374:side:c1#1|F377:side"
      ],
      "type": "fillet",
      "edges": [
        [34.244, -1.692, 12.4]
      ],
      "radius": "0.7",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 421,
      "name": "StealthSpoolPostRimFillet",
      "suppressed": false,
      "param_names": [
        "d212"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        }
      ],
      "edge_names": [
        "F343:side:l3#[F374:side:c1]|F374:side:c1#2"
      ],
      "type": "fillet",
      "edges": [
        [40.815, 5.944, 10.05]
      ],
      "radius": "0.6",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 422,
      "name": "StealthSpoolOuterRimFillet",
      "suppressed": false,
      "param_names": [
        "d213"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        }
      ],
      "edge_names": [
        "F343:side:l3#[F337:side:l1,F337:side:l3,F339:side:l2,F343:side:a1,F356:side:l1,F358:bottom,F358:top,F374:side:a1,F374:side:a2,F374:side:l1,F374:side:l2]|F374:side:a1#[F375:blend(F374:side:a1|F374:side:l2)]"
      ],
      "type": "fillet",
      "edges": [
        [39.602, 7.99, 9.658]
      ],
      "radius": "0.65",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 423,
      "name": "CollarPortRimFillet",
      "suppressed": false,
      "param_names": [
        "d214"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        }
      ],
      "edge_names": [
        "F350:side|F356:side:l7~1",
        "F350:side|F356:side:l7~1",
        "F354:side|F356:side:l7~1",
        "F354:side|F356:side:l7~2"
      ],
      "type": "fillet",
      "edges": [
        [5.3, 2.425, 5.449999999999999],
        [5.3, 2.425, 2.15],
        [5.3, -2.425, 5.449999999999999],
        [5.3, -2.425, 2.15]
      ],
      "radius": "0.7",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 424,
      "name": "CoreEarRoofFillet",
      "suppressed": false,
      "param_names": [
        "d215"
      ],
      "edge_refs": [
        {
          "dir": [1.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [1.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        }
      ],
      "edge_names": [
        "F346:side:l1#[F346:top,F358:top]|F346:top",
        "F346:bottom|F346:side:l1#[F346:bottom,F358:bottom]"
      ],
      "type": "fillet",
      "edges": [
        [14.0, 5.2, 5.3],
        [14.0, -5.2, 5.3]
      ],
      "radius": "0.65",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 425,
      "name": "CoreRearWallCornerFillet",
      "suppressed": false,
      "param_names": [
        "d216"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 1.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 1.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        }
      ],
      "edge_names": [
        "F346:top|F356:side:l7",
        "F346:bottom|F356:side:l7"
      ],
      "type": "fillet",
      "edges": [
        [5.3, 5.2, 4.0],
        [5.3, -5.2, 4.0]
      ],
      "radius": "0.4",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 426,
      "name": "CoreCorridorRoofFillet",
      "suppressed": false,
      "param_names": [
        "d217"
      ],
      "edge_refs": [
        {
          "dir": [1.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [1.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        }
      ],
      "edge_names": [
        "F356:side:l1|F358:top",
        "F356:side:l1|F358:bottom"
      ],
      "type": "fillet",
      "edges": [
        [14.0, 3.3, 6.35],
        [14.0, -3.3, 6.35]
      ],
      "radius": "0.8",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 427,
      "name": "CoreUPocketFloorFillet",
      "suppressed": false,
      "param_names": [
        "d218"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        }
      ],
      "edge_names": [
        "F360:side:a1#[F346:top,F360:top]|F360:top",
        "F360:bottom|F360:side:a1#[F346:bottom,F360:bottom]"
      ],
      "type": "fillet",
      "edges": [
        [10.2, 6.65, -1.5],
        [10.2, -6.65, -1.5]
      ],
      "radius": "0.8",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 428,
      "name": "CoreUPocketMouthFillet",
      "suppressed": false,
      "param_names": [
        "d219"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        }
      ],
      "edge_names": [
        "F346:top|F360:side:a1#[F346:top,F360:top]",
        "F346:bottom|F360:side:a1#[F346:bottom,F360:bottom]"
      ],
      "type": "fillet",
      "edges": [
        [10.2, 5.2, -1.5],
        [10.2, -5.2, -1.5]
      ],
      "radius": "0.6",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 429,
      "name": "CoreFullJawAndCheekFillet",
      "suppressed": false,
      "param_names": [
        "d220"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        }
      ],
      "edge_names": [
        "F337:side:a1#[F337:side:l3]|F343:side:a2#[F337:side:l3,F346:top]",
        "F337:side:a1#[F337:side:l1]|F343:side:a2#[F337:side:l1,F346:bottom]",
        "F339:side:l2#2|F343:side:l3#[F337:side:l1,F337:side:l3,F339:side:l2,F343:side:a1,F356:side:l1,F358:bottom,F358:top,F374:side:a1,F374:side:a2,F374:side:l1,F374:side:l2]",
        "F339:side:l2#1|F343:side:l3#[F337:side:l1,F337:side:l3,F339:side:l2,F343:side:a1,F356:side:l1,F358:bottom,F358:top,F374:side:a1,F374:side:a2,F374:side:l1,F374:side:l2]"
      ],
      "type": "fillet",
      "edges": [
        [22.624, 9.042, -6.067],
        [22.624, -9.042, -6.067],
        [52.513, 7.087, 13.834],
        [52.513, -7.087, 13.834]
      ],
      "radius": "0.9",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 430,
      "name": "LeverJournalRootFillet",
      "suppressed": false,
      "param_names": [
        "d221"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000001],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000001],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        }
      ],
      "edge_names": [
        "F387:top|F388:side#[F387:top,F388:top]",
        "F387:bottom|F388:side#[F387:bottom,F388:bottom]"
      ],
      "type": "fillet",
      "edges": [
        [17.771, 4.95, -3.802],
        [17.771, -4.95, -3.802]
      ],
      "radius": "0.8",
      "body": "StealthBarEndLever",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 431,
      "name": "LeverJournalTipChamfer",
      "suppressed": false,
      "param_names": [
        "d222"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000001],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000001],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        }
      ],
      "edge_names": [
        "F388:side#[F387:top,F388:top]|F388:top",
        "F388:bottom|F388:side#[F387:bottom,F388:bottom]"
      ],
      "type": "chamfer",
      "edges": [
        [17.771, 6.5, -3.802],
        [17.771, -6.5, -3.802]
      ],
      "distance": "0.6",
      "body": "StealthBarEndLever",
      "measure": "exact"
    },
    {
      "id": 432,
      "name": "LeverPivotBoreChamfer",
      "suppressed": false,
      "param_names": [
        "d223"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000001],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000001],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        }
      ],
      "edge_names": [
        "F388:top|F389:side#[F388:top,F391:top]",
        "F388:bottom|F389:side#[F388:bottom,F391:bottom]"
      ],
      "type": "chamfer",
      "edges": [
        [15.563, 6.5, -2.248],
        [15.563, -6.5, -2.248]
      ],
      "distance": "0.3",
      "body": "StealthBarEndLever",
      "measure": "exact"
    },
    {
      "id": 433,
      "name": "LeverSocketBackFillet",
      "suppressed": false,
      "param_names": [
        "d224"
      ],
      "edge_refs": [
        {
          "dir": [0.0, -1.0, 0.0],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000001],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        }
      ],
      "edge_names": [
        "F400:bottom|F400:side:l3"
      ],
      "type": "fillet",
      "edges": [
        [42.0, 0.0, 8.1]
      ],
      "radius": "0.8",
      "body": "StealthBarEndLever",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 434,
      "name": "LeverSocketMouthChamfer",
      "suppressed": false,
      "param_names": [
        "d225"
      ],
      "edge_refs": [
        {
          "dir": [0.0, -1.0, 0.0],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000001],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        }
      ],
      "edge_names": [
        "F383:-x|F400:side:l3"
      ],
      "type": "chamfer",
      "edges": [
        [44.0, 0.0, 8.1]
      ],
      "distance": "0.45",
      "body": "StealthBarEndLever",
      "measure": "exact"
    },
    {
      "id": 435,
      "name": "LeverSlotBackWallFillet",
      "suppressed": false,
      "param_names": [
        "d226"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, -1.0],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000001],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        },
        {
          "dir": [0.0, 0.0, -1.0],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000001],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        }
      ],
      "edge_names": [
        "F391:side:l2#[F379:side:l2,F402:side:a3,F402:side:a4,F402:side:l3]|F391:top",
        "F391:bottom|F391:side:l2#[F379:side:l2,F402:side:a3,F402:side:a4,F402:side:l3]"
      ],
      "type": "fillet",
      "edges": [
        [39.2, 3.3, 7.442],
        [39.2, -3.3, 7.442]
      ],
      "radius": "0.8",
      "body": "StealthBarEndLever",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 436,
      "name": "LeverTwinBoreFrontFillet",
      "suppressed": false,
      "param_names": [
        "d227"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 1.0, 0.0],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000001],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        }
      ],
      "edge_names": [
        "F400:bottom|F402:side:l3"
      ],
      "type": "fillet",
      "edges": [
        [42.0, 0.0, 6.4]
      ],
      "radius": "0.75",
      "body": "StealthBarEndLever",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 437,
      "name": "LeverTwinBoreRearFillet",
      "suppressed": false,
      "param_names": [
        "d228"
      ],
      "edge_refs": [
        {
          "dir": [0.0, -1.0, 0.0],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000001],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        },
        {
          "dir": [0.0, 1.0, 0.0],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000001],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        }
      ],
      "edge_names": [
        "F391:side:l2#[F379:side:l2,F402:side:a3,F402:side:a4,F402:side:l3]|F402:side:l3",
        "F391:side:l2#[F391:side:l3,F402:side:a1,F402:side:a2,F402:side:l1]|F402:side:l1"
      ],
      "type": "fillet",
      "edges": [
        [39.2, 0.0, 6.4],
        [39.2, 0.0, 2.9]
      ],
      "radius": "0.75",
      "body": "StealthBarEndLever",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 438,
      "name": "LeverSlotInternalFillet",
      "suppressed": false,
      "param_names": [
        "d229"
      ],
      "edge_refs": [
        {
          "dir": [-0.9208744535402859, 0.0, -0.3898592577031867],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000001],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        },
        {
          "dir": [-0.9208744535402859, 0.0, -0.3898592577031867],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000001],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        }
      ],
      "edge_names": [
        "F391:side:l3|F391:top",
        "F391:bottom|F391:side:l3"
      ],
      "type": "fillet",
      "edges": [
        [32.35, 3.3, -1.1],
        [32.35, -3.3, -1.1]
      ],
      "radius": "0.8",
      "body": "StealthBarEndLever",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 439,
      "name": "LeverShutterInternalFillet",
      "suppressed": false,
      "param_names": [
        "d230"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000001],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000001],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        }
      ],
      "edge_names": [
        "F391:top|F393:side:a2",
        "F391:bottom|F393:side:a2"
      ],
      "type": "fillet",
      "edges": [
        [15.566, 3.3, -7.252],
        [15.566, -3.3, -7.252]
      ],
      "radius": "0.25",
      "body": "StealthBarEndLever",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 440,
      "name": "LeverShutterOuterBreak",
      "suppressed": false,
      "param_names": [
        "d231"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000001],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000001],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        }
      ],
      "edge_names": [
        "F387:top|F393:side:a1",
        "F387:bottom|F393:side:a1"
      ],
      "type": "fillet",
      "edges": [
        [15.885, 4.95, -8.973],
        [15.885, -4.95, -8.973]
      ],
      "radius": "0.45",
      "body": "StealthBarEndLever",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 441,
      "name": "LeverSlotTopBreak",
      "suppressed": false,
      "param_names": [
        "d232"
      ],
      "edge_refs": [
        {
          "dir": [-0.9518693750906182, 0.0, -0.3065039849081836],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000003],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        },
        {
          "dir": [0.9518693750906182, 0.0, 0.3065039849081836],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000003],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        }
      ],
      "edge_names": [
        "F379:side:l2|F391:top",
        "F379:side:l2|F391:bottom"
      ],
      "type": "fillet",
      "edges": [
        [31.056, 3.3, 6.379],
        [31.056, -3.3, 6.379]
      ],
      "radius": "1",
      "body": "StealthBarEndLever",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 442,
      "name": "LeverKnobMatingBreak",
      "suppressed": false,
      "param_names": [
        "d233"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 1.0],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000003],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        },
        {
          "dir": [0.0, 0.0, -1.0],
          "min": [9.199989057904222, -10.832474349162204, -9.100000000000003],
          "max": [44.000000000000014, 10.832474349162196, 10.546975279713614]
        }
      ],
      "edge_names": [
        "F381:side:l1|F383:-x",
        "F381:side:l2|F383:-x"
      ],
      "type": "fillet",
      "edges": [
        [44.0, 9.977, 8.622],
        [44.0, -9.977, 8.622]
      ],
      "radius": "0.5",
      "body": "StealthBarEndLever",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 443,
      "name": "KnobSpigotRootFillet",
      "suppressed": false,
      "param_names": [
        "d234"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 1.0, 0.0],
          "min": [42.199999999999996, -9.960044776021304, -1.3307197995432694],
          "max": [55.50000000000003, 9.960044776021308, 14.250000000000005]
        }
      ],
      "edge_names": [
        "F398:-x|F404:side:l3"
      ],
      "type": "fillet",
      "edges": [
        [44.4, 0.0, 7.8]
      ],
      "radius": "0.8",
      "body": "StealthBarEndKnob",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 444,
      "name": "KnobSpigotTipChamfer",
      "suppressed": false,
      "param_names": [
        "d235"
      ],
      "edge_refs": [
        {
          "dir": [0.0, -1.0, 0.0],
          "min": [42.199999999999996, -9.960044776021304, -1.3307197995432694],
          "max": [55.50000000000003, 9.960044776021308, 14.250000000000005]
        }
      ],
      "edge_names": [
        "F404:bottom|F404:side:l3"
      ],
      "type": "chamfer",
      "edges": [
        [42.2, 0.0, 7.8]
      ],
      "distance": "0.45",
      "body": "StealthBarEndKnob",
      "measure": "exact"
    },
    {
      "id": 445,
      "name": "KnobMouthLineFillet",
      "suppressed": false,
      "param_names": [
        "d236"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 1.0, 0.0],
          "min": [42.199999999999996, -9.960044776021304, -1.3307197995432694],
          "max": [55.50000000000003, 9.960044776021308, 14.250000000000005]
        }
      ],
      "edge_names": [
        "F404:bottom|F406:side:l3"
      ],
      "type": "fillet",
      "edges": [
        [42.2, 0.0, 6.2]
      ],
      "radius": "0.75",
      "body": "StealthBarEndKnob",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 446,
      "name": "KnobOuterClawFillet",
      "suppressed": false,
      "param_names": [
        "d237"
      ],
      "edge_refs": [
        {
          "dir": [-0.9510889974350577, 0.04048458601736593, -0.3062527016256011],
          "min": [42.199999999999996, -9.960044776021304, -1.3307197995432694],
          "max": [55.50000000000003, 9.960044776021308, 14.250000000000005]
        },
        {
          "dir": [0.9510889974350577, 0.04048458601736593, 0.3062527016256011],
          "min": [42.199999999999996, -9.960044776021304, -1.3307197995432694],
          "max": [55.50000000000003, 9.960044776021308, 14.250000000000005]
        }
      ],
      "edge_names": [
        "F394:side:l2|F396:side:l1",
        "F394:side:l2|F396:side:l2"
      ],
      "type": "fillet",
      "edges": [
        [45.304, 9.922, 10.967],
        [45.304, -9.922, 10.967]
      ],
      "radius": "1",
      "body": "StealthBarEndKnob",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 447,
      "name": "KnobTopPerimeterBreak",
      "suppressed": false,
      "param_names": [
        "d238"
      ],
      "edge_refs": [
        {
          "dir": [0.0, -1.0, 0.0],
          "min": [42.199999999999996, -9.960044776021306, -1.3307197995432694],
          "max": [55.500000000000036, 9.960044776021308, 13.877433533320898]
        },
        {
          "dir": [0.0, 0.0, 1.0],
          "min": [42.199999999999996, -9.960044776021306, -1.3307197995432694],
          "max": [55.500000000000036, 9.960044776021308, 13.877433533320898]
        },
        {
          "dir": [0.0, 0.0, -1.0],
          "min": [42.199999999999996, -9.960044776021306, -1.3307197995432694],
          "max": [55.500000000000036, 9.960044776021308, 13.877433533320898]
        }
      ],
      "edge_names": [
        "F394:side:l2|F398:-x",
        "F396:side:l1|F398:-x",
        "F396:side:l2|F398:-x"
      ],
      "type": "fillet",
      "edges": [
        [44.4, 0.0, 10.676],
        [44.4, 9.96, 8.841],
        [44.4, -9.96, 8.841]
      ],
      "radius": "0.65",
      "body": "StealthBarEndKnob",
      "turn": "auto",
      "overflow": "keep_edges"
    },
    {
      "id": 448,
      "name": "BossHexBoreRootFillet",
      "suppressed": false,
      "param_names": [
        "d239"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [1.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [1.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [1.0, 2.0418367496429155e-16, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [1.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [1.0, 4.0836734992858245e-16, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        },
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-100.00000000000001, -11.850209262227184, -11.850000000000001],
          "max": [55.5, 11.850209262227187, 30.220416934809535]
        }
      ],
      "edge_names": [
        "F112:side#[F112:bottom,F112:top]#2|F287:side:l1",
        "F112:side#[F112:bottom,F112:top]#2|F287:side:l2",
        "F112:side#[F112:bottom,F112:top]#2|F287:side:l3",
        "F112:side#[F112:bottom,F112:top]#2|F287:side:l4",
        "F112:side#[F112:bottom,F112:top]#2|F287:side:l5",
        "F112:side#[F112:bottom,F112:top]#2|F287:side:l6",
        "F112:side#[F112:top]|F287:side:l1@F289.1",
        "F112:side#[F112:top]|F287:side:l2@F289.1",
        "F112:side#[F112:top]|F287:side:l3@F289.1",
        "F112:side#[F112:top]|F287:side:l4@F289.1",
        "F112:side#[F112:top]|F287:side:l5@F289.1",
        "F112:side#[F112:top]|F287:side:l6@F289.1",
        "F112:side#[F112:bottom,F287:side:l1@F290.1]|F287:side:l1@F290.1",
        "F112:side#[F112:bottom,F112:top]#2|F287:side:l4@F290.1",
        "F112:side#[F112:bottom,F112:top]#2|F287:side:l5@F290.1",
        "F112:side#[F112:bottom,F112:top]#2|F287:side:l6@F290.1"
      ],
      "type": "fillet",
      "edges": [
        [-10.856, 1.815, -6.709],
        [-14.0, 3.63, -5.927],
        [-17.144, 1.815, -6.709],
        [-17.144, -1.815, -6.709],
        [-14.0, -3.63, -5.927],
        [-10.856, -1.815, -6.709],
        [-24.856, -6.718, 1.783],
        [-28.0, -6.948, -0.18],
        [-31.144, -6.718, 1.783],
        [-31.144, -4.903, 4.926],
        [-28.0, -3.318, 6.107],
        [-24.856, -4.903, 4.926],
        [-38.856, 4.903, 4.926],
        [-45.144, 6.718, 1.783],
        [-42.0, 6.948, -0.18],
        [-38.856, 6.718, 1.783]
      ],
      "radius": "1",
      "body": "StealthBarEndCore",
      "turn": "auto",
      "overflow": "keep_edges"
    }
  ],
  "next_id": 449,
  "deleted_feature_names": {
    "9": "HornFullPerimeterFillet",
    "14": "BottomSpoolRing",
    "15": "Extrude2",
    "16": "BottomFrontKeyway",
    "17": "Extrude3",
    "18": "Cylinder1",
    "26": "HeadShoulderFillet",
    "27": "BottomSpoolFloorFillet",
    "29": "KnobSocketRimFillet",
    "124": "RearKnotSlots",
    "125": "Extrude9",
    "136": "Sphere2",
    "137": "KnobTrimSketch",
    "138": "Extrude12",
    "139": "KnobCollarGroove",
    "140": "Revolve2",
    "143": "KnobEntryFillets",
    "149": "HornPostCombinePerimeterFillet",
    "150": "ChannelLipChamfer",
    "151": "BottomSpoolOuterChamfer",
    "152": "HornPocketOuterRimFillet",
    "156": "BottomSpoolPostRimFillet",
    "157": "BottomSpoolFloorFillet",
    "158": "Cylinder10",
    "159": "SpoolBellyBottomFillet",
    "160": "Combine6",
    "168": "SpoolPostRimFillet",
    "169": "BellyS0",
    "170": "BellyS1",
    "171": "BellyS2",
    "172": "Loft2",
    "173": "Combine7",
    "174": "OrganicSpoolPostRimFillet",
    "193": "HornBarrelRootFillet",
    "200": "KnobEntryFilletsV7",
    "201": "RearEndPlugOuter",
    "202": "RearEndPlugInner",
    "204": "RearUTurnCut",
    "205": "RearBoreDrainHole",
    "214": "ChannelLipChamfer",
    "230": "KeywayTailPath",
    "231": "KeywayTailPipe",
    "267": "SpoolPostRootFillet",
    "268": "SpoolCeilingOuterFillet"
  },
  "next_component_color_index": 0,
  "visibility": {
    "hidden_bodies": [],
    "hidden_occurrences": [],
    "hidden_origin": [],
    "hidden_sketches": [
      1,
      2,
      3,
      4,
      5,
      7,
      10,
      14,
      16,
      19,
      21,
      24,
      100,
      102,
      103,
      108,
      122,
      124,
      128,
      130,
      137,
      139,
      141,
      161,
      163,
      165,
      169,
      170,
      171,
      175,
      176,
      177,
      178,
      179,
      203,
      250,
      286,
      194,
      318,
      320,
      321,
      322,
      323,
      324,
      325,
      326,
      327,
      328,
      329,
      330,
      331,
      332,
      333,
      334,
      335,
      336,
      338,
      342,
      345,
      355,
      357,
      359,
      365,
      367,
      369,
      371,
      373,
      378,
      380,
      386,
      390,
      392,
      395,
      399,
      401,
      403,
      405,
      407,
      408,
      416
    ],
    "shown_sketches": []
  }
}