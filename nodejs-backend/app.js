const express = require('express');
const cors = require('cors');
const app = express();
const PORT = 3001;

// Middleware
app.use(cors());
app.use(express.json());

// Hunde data (JSON array)
const dogs = [
    {
        id: 1,
        name: "Fido",
        breed: "Golden Retriever",
        age: 3,
        description: "En venlig og energisk hund der elsker at lege"
    },
    {
        id: 2,
        name: "Bella",
        breed: "Labrador",
        age: 5,
        description: "En kælen familiehund der elsker børn"
    },
    {
        id: 3,
        name: "Max",
        breed: "German Shepherd",
        age: 4,
        description: "En intelligent og loyal vagthund"
    },
    {
        id: 4,
        name: "Luna",
        breed: "Husky",
        age: 2,
        description: "En smuk og aktiv hund der elsker sne"
    }
];

// GET endpoint for at hunde
app.get('/api/dogs', (req, res) => {
    //console.log('Hunde data requested');
    res.json(dogs);
});

// GET specifik hund
app.get('/api/dogs/:id', (req, res) => {
    const dog = dogs.find(d => d.id === parseInt(req.params.id));
    if (dog) {
        res.json(dog);
    } else {
        res.status(404).json({ error: 'Hund ikke fundet' });
    }
});

app.listen(PORT, () => {
    console.log(`Dog service running on port ${PORT}`);
});